package ru.sapegin.util;

import ru.sapegin.dto.ErrorLogDTO;

public interface ErrorLogStorage {
    void save(ErrorLogDTO errorLogDTO);
}
