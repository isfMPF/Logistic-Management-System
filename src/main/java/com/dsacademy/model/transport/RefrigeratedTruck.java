package com.dsacademy.model.transport;

import com.dsacademy.enums.TransportStatus;

/**
 * Класс, представляющий рефрижераторный грузовик.
 * Наследуется от {@link AbstractTransport} и используется для перевозки грузов,
 * требующих поддержания низкой температуры.
 */
public class RefrigeratedTruck extends AbstractTransport {

    /**
     * Конструктор для создания рефрижераторного грузовика.
     *
     * @param id           уникальный идентификатор транспорта
     * @param model        модель грузовика
     * @param loadCapacity максимальная грузоподъемность
     * @param maxVolume    максимальный объем
     * @param costPerKm    стоимость километра перевозки
     * @param averageSpeed средняя скорость
     * @param status       статус транспорта
     */
    public RefrigeratedTruck(Long id, String model, double loadCapacity, double maxVolume, double costPerKm, double averageSpeed, TransportStatus status) {
        super(id, model, loadCapacity, maxVolume, costPerKm, averageSpeed, status);
    }

    /**
     * Возвращает строковое представление рефрижераторного грузовика.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
