package com.dsacademy.exceptions;

/**
 * Исключение, выбрасываемое, когда транспорт не найден в системе.
 */
public class TransportNotFoundException extends RuntimeException {
    /** Создает исключение без сообщения. */
    public TransportNotFoundException() {
    }

    /**
     * Создает исключение с указанным сообщением.
     * @param message описание ошибки
     */
    public TransportNotFoundException(String message) {
        super(message);
    }
}
