package com.dsacademy.model.cargo;

import com.dsacademy.enums.CargoStatus;

import java.time.LocalDate;


/**
 * Класс, представляющий скоропортящийся груз.
 * Наследуется от абстрактного класса Cargo.
 * Используется для грузов с ограниченным сроком годности.
 */
public class PerishableCargo extends AbstractCargo {

    private LocalDate expireDay;

    /**
     * Конструктор для создания скоропортящегося груза.
     *
     * @param id уникальный идентификатор груза
     * @param weight вес груза в килограммах
     * @param volume объем груза в кубических метрах
     * @param value ценность груза
     * @param origin город отправления
     * @param destination город назначения
     * @param date дата истечения срока годности
     */
    public PerishableCargo(Long id, double weight, double volume, double value, String origin, String destination,
                           LocalDate date) {
        super(id, weight, volume, value, origin, destination, CargoStatus.NEW);
        this.expireDay = date;
    }

    /**
     * Возвращает строковое представление скоропортящегося груза, включая дату истечения срока годности.
     */
    @Override
    public String toString() {
        return super.toString() + ", expireDay=" + expireDay
                + '}';
    }
}
