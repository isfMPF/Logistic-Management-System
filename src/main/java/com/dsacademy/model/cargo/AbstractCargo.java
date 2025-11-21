package com.dsacademy.model.cargo;

import com.dsacademy.enums.CargoStatus;
import lombok.Getter;
import lombok.Setter;

/**
 * Абстрактный класс, представляющий общий груз.
 * Содержит информацию о весе, объеме, ценности, пунктах отправления и назначения,
 * статусе и стоимости доставки.
 */
@Getter
@Setter
public abstract class AbstractCargo {

    private final Long id;
    private double weight;
    private double volume;
    private double value; // ценность
    private String origin;
    private String destination;
    private CargoStatus status;
    private double deliveryCost;


    /**
     * Конструктор для создания груза.
     *
     * @param id уникальный идентификатор
     * @param weight вес груза
     * @param volume объем груза
     * @param value ценность груза
     * @param origin город отправления
     * @param destination город назначения
     * @param cargoStatus начальный статус груза
     */
    public AbstractCargo(Long id, double weight, double volume, double value, String origin, String destination,
                         CargoStatus cargoStatus) {
        this.id = id;
        this.weight = weight;
        this.volume = volume;
        this.value = value;
        this.origin = origin;
        this.destination = destination;
        this.status = cargoStatus;
    }

    /**
     * Возвращает строковое представление груза.
     */
    @Override
    public String toString() {
        return "Cargo{"
                + "id=" + id
                + ", weight=" + weight
                + ", volume=" + volume
                + ", value=" + value
                + ", origin='" + origin + '\''
                + ", destination='" + destination + '\''
                + ", status=" + status
                + ", deliveryCost=" + deliveryCost;
    }

    /**
     * Сравнивает грузы по идентификатору.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AbstractCargo cargo = (AbstractCargo) o;
        return id != null && id.equals(cargo.id);
    }

    /**
     * Вычисляет хеш-код по идентификатору груза.
     */
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }


}
