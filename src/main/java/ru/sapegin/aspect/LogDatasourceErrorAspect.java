package ru.sapegin.aspect;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import ru.sapegin.dto.ErrorLogDTO;
import ru.sapegin.util.ErrorLogStorage;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Arrays;

@Slf4j
@Aspect
@RequiredArgsConstructor
public class LogDatasourceErrorAspect {

    @Value("${spring.application.name:unknown-service}")
    private String applicationName;

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ErrorLogStorage errorLogStorage;

    @Pointcut("@annotation(ru.sapegin.aspect.annotation.LogDatasourceError)")
    public void errorMethods() {}

    @AfterThrowing(pointcut = "errorMethods()", throwing = "exception")
    public void handleException(JoinPoint joinPoint, Throwable exception) {
        var timestamp = Instant.now().toString();
        var methodSignature = joinPoint.getSignature().toString();
        var stacktrace = ExceptionUtils.getStackTrace(exception);
        var exceptionMessage = exception.getMessage();
        var methodParams = Arrays.toString(joinPoint.getArgs());
        var errorLogDTO = new ErrorLogDTO(timestamp, methodSignature, stacktrace, exceptionMessage, methodParams);

        try {
            var record = new ProducerRecord<String, Object>("service_logs", applicationName, errorLogDTO);
            record.headers().add(new RecordHeader("type", "ERROR".getBytes(StandardCharsets.UTF_8)));
            kafkaTemplate.send(record);
            log.warn("Исключение отправлено в топик service_logs");
            errorLogStorage.save(errorLogDTO);
        } catch (Exception e) {
            log.warn("Не удалось отправить ошибку в Kafka, сохраняем в БД");
            errorLogStorage.save(errorLogDTO);
        }

        log.error("Перехвачено исключение: {}", errorLogDTO, exception);
    }
}
