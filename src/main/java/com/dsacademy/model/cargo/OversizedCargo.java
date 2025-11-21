package com.dsacademy.model.cargo;

import com.dsacademy.enums.CargoStatus;

/**
 * Класс, представляющий негабаритный груз.
 * Наследуется от абстрактного класса Cargo.
 * Используется для грузов с большими габаритами или весом, требующих специального транспорта.
 */
public class OversizedCargo extends AbstractCargo {


    /**
     * Конструктор для создания негабаритного груза.
     *
     * @param id уникальный идентификатор груза
     * @param weight вес груза в килограммах
     * @param volume объем груза в кубических метрах
     * @param value ценность груза
     * @param origin город отправления
     * @param destination город назначения
     */
    public OversizedCargo(Long id, double weight, double volume, double value, String origin, String destination) {
        super(id, weight, volume, value, origin, destination, CargoStatus.NEW);
    }

    /**
     * Возвращает строковое представление негабаритного груза.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
