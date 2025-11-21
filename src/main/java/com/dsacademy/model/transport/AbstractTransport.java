package com.dsacademy.model.transport;


import com.dsacademy.enums.TransportStatus;
import lombok.Getter;
import lombok.Setter;
/**
 * Абстрактный класс, представляющий транспортное средство.
 * Содержит общие характеристики транспорта, такие как грузоподъемность,
 * объем, стоимость километра, средняя скорость и статус.
 */
@Getter
@Setter
public abstract class AbstractTransport {

    private final Long id;
    private String model;
    private double loadCapacity;
    private double maxVolume;
    private double costPerKm;
    private double averageSpeed;
    private TransportStatus status;


    /**
     * Конструктор для создания транспорта.
     *
     * @param id           уникальный идентификатор транспорта
     * @param model        модель транспорта
     * @param loadCapacity максимальная грузоподъемность
     * @param maxVolume    максимальный объем
     * @param costPerKm    стоимость километра перевозки
     * @param averageSpeed средняя скорость
     * @param status       статус транспорта
     */
    public AbstractTransport(Long id, String model, double loadCapacity, double maxVolume, double costPerKm, double averageSpeed, TransportStatus status) {
        this.id = id;
        this.model = model;
        this.loadCapacity = loadCapacity;
        this.maxVolume = maxVolume;
        this.costPerKm = costPerKm;
        this.averageSpeed = averageSpeed;
        this.status = status;
    }

    /**
     * Возвращает строковое представление транспорта.
     */
    @Override
    public String toString() {
        return "Transport{"
                + "id=" + id
                + ", model='" + model + '\''
                + ", loadCapacity=" + loadCapacity
                + ", maxVolume=" + maxVolume
                + ", costPerKm=" + costPerKm
                + ", averageSpeed=" + averageSpeed
                + ", status=" + status
                + '}';
    }


}
