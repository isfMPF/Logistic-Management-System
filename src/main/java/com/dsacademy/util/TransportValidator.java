package com.dsacademy.util;

import com.dsacademy.model.transport.AbstractTransport;

/**
 * Утилита для проверки корректности объектов транспорта.
 */
public final class TransportValidator {

    /**
     * Проверяет объект транспорта на корректность.
     * Выбрасывает IllegalArgumentException в случае некорректных значений.
     *
     * @param transport объект транспорта для проверки
     * @throws IllegalArgumentException если транспорт null или его поля некорректны
     */
    public static void validate(AbstractTransport transport) {
        if (transport == null) {
            throw new IllegalArgumentException("Transport не может быть null");
        }
        if (transport.getId() == null) {
            throw new IllegalArgumentException("Id транспорта не может быть null");
        }
        if (transport.getLoadCapacity() <= 0) {
            throw new IllegalArgumentException("Грузоподъёмность транспорта должна быть положительной");
        }
        if (transport.getMaxVolume() <= 0) {
            throw new IllegalArgumentException("Максимальный объём транспорта должен быть положительным");
        }
        if (transport.getCostPerKm() <= 0) {
            throw new IllegalArgumentException("Стоимость километра должна быть положительной");
        }
        if (transport.getAverageSpeed() <= 0) {
            throw new IllegalArgumentException("Средняя скорость транспорта должна быть положительной");
        }
    }
}
