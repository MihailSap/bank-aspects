package ru.sapegin.util;

import ru.sapegin.dto.ErrorLogDTO;

public interface ErrorStorage {
    void save(ErrorLogDTO errorLogDTO);
}
