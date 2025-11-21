package com.dsacademy.exceptions;

/**
 * Исключение, которое выбрасывается, когда груз не найден в системе.
 */
public class CargoNotFoundException extends RuntimeException {

    /**
     * Создает новое исключение без сообщения.
     */
    public CargoNotFoundException() {
    }


    /**
     * Создает новое исключение с указанным сообщением.
     *
     * @param message описание ошибки
     */
    public CargoNotFoundException(String message) {
        super(message);
    }
}
