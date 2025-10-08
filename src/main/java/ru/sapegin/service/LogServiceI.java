package ru.sapegin.service;

import ru.sapegin.dto.RequestLogDTO;

public interface LogServiceI {

    String getParsedParams(String params);

    String getBody(Object result);

    void sendRequestLog(RequestLogDTO requestLogDTO, String applicationName);
}
