package com.dsacademy.model.transport;

import com.dsacademy.enums.TransportStatus;

/**
 * Класс, представляющий малотоннажный фургон.
 * Наследуется от {@link AbstractTransport} и используется для перевозки небольших грузов.
 */
public class Van extends AbstractTransport {

    /**
     * Конструктор для создания фургона.
     *
     * @param id           уникальный идентификатор транспорта
     * @param model        модель фургона
     * @param loadCapacity максимальная грузоподъемность
     * @param maxVolume    максимальный объем
     * @param costPerKm    стоимость километра перевозки
     * @param averageSpeed средняя скорость
     * @param status       статус транспорта
     */
    public Van(Long id, String model, double loadCapacity, double maxVolume, double costPerKm, double averageSpeed,
               TransportStatus status) {
        super(id, model, loadCapacity, maxVolume, costPerKm, averageSpeed, status);
    }

    /**
     * Возвращает строковое представление фургона.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
