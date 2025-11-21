package com.dsacademy.exceptions;

/**
 * Исключение, выбрасываемое, когда маршрут не найден в системе.
 */
public class RouteNotFoundException extends RuntimeException {
    /** Создает исключение без сообщения. */
    public RouteNotFoundException() {
    }


    /**
     * Создает исключение с указанным сообщением.
     * @param message описание ошибки
     */
    public RouteNotFoundException(String message) {
        super(message);
    }
}
