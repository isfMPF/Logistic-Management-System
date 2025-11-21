package com.dsacademy.model.cargo;

import com.dsacademy.enums.CargoStatus;

/**
 * Класс, представляющий стандартный груз.
 * Наследуется от абстрактного класса Cargo.
 * Используется для обычных грузов без особых требований к хранению или обработке.
 */
public class StandardCargo extends AbstractCargo {

    /**
     * Конструктор для создания стандартного груза.
     *
     * @param id уникальный идентификатор груза
     * @param weight вес груза в килограммах
     * @param volume объем груза в кубических метрах
     * @param value ценность груза
     * @param origin город отправления
     * @param destination город назначения
     */
    public StandardCargo(Long id, double weight, double volume, double value, String origin, String destination) {
        super(id, weight, volume, value, origin, destination, CargoStatus.NEW);
    }

    /**
     * Возвращает строковое представление стандартного груза.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
