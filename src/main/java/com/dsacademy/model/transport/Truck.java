package com.dsacademy.model.transport;

import com.dsacademy.enums.TransportStatus;

/**
 * Класс, представляющий обычный грузовой автомобиль.
 * Наследуется от {@link AbstractTransport} и используется для перевозки стандартных грузов.
 */
public class Truck extends AbstractTransport {

    /**
     * Конструктор для создания грузового автомобиля.
     *
     * @param id           уникальный идентификатор транспорта
     * @param model        модель грузовика
     * @param loadCapacity максимальная грузоподъемность
     * @param maxVolume    максимальный объем
     * @param costPerKm    стоимость километра перевозки
     * @param averageSpeed средняя скорость
     * @param status       статус транспорта
     */
    public Truck(Long id, String model, double loadCapacity, double maxVolume, double costPerKm, double averageSpeed,
                 TransportStatus status) {
        super(id, model, loadCapacity, maxVolume, costPerKm, averageSpeed, status);
    }

    /**
     * Возвращает строковое представление грузового автомобиля.
     */
    @Override
    public String toString() {
        return super.toString();
    }

}
