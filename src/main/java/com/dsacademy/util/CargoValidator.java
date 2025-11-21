package com.dsacademy.util;

import com.dsacademy.model.cargo.AbstractCargo;

/**
 * Утилитарный класс для валидации объектов Cargo.
 * Проверяет корректность полей груза перед сохранением или обработкой.
 */
public final class CargoValidator {

    /**
     * Валидирует объект груза.
     *
     * @param cargo объект груза
     * @throws IllegalArgumentException если любой из параметров груза некорректен
     */
    public static void validate(AbstractCargo cargo) {
        if (cargo == null) {
            throw new IllegalArgumentException("Cargo не может быть null");
        }
        if (cargo.getId() == null) {
            throw new IllegalArgumentException("Id груза не может быть null");
        }
        if (cargo.getWeight() <= 0) {
            throw new IllegalArgumentException("Вес груза должен быть положительным");
        }
        if (cargo.getVolume() <= 0) {
            throw new IllegalArgumentException("Объём груза должен быть положительным");
        }
        if (cargo.getValue() <= 0) {
            throw new IllegalArgumentException("Ценность груза должна быть положительной");
        }
        if (cargo.getDestination() == null || cargo.getDestination().isBlank()) {
            throw new IllegalArgumentException("Destination не может быть пустым");
        }
    }
}
