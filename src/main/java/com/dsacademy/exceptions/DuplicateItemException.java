package com.dsacademy.exceptions;

/**
 * Исключение, выбрасываемое при попытке добавить дублирующий элемент в систему.
 */
public class DuplicateItemException extends RuntimeException {

    /** Создает исключение без сообщения. */
    public DuplicateItemException() {
    }

    /**
     * Создает исключение с указанным сообщением.
     * @param message описание ошибки
     */
    public DuplicateItemException(String message) {
        super(message);
    }
}
