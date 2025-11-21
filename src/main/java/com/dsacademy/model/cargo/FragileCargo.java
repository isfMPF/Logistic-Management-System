package com.dsacademy.model.cargo;

import com.dsacademy.enums.CargoStatus;
import com.dsacademy.enums.FragileType;

/**
 * Класс, представляющий хрупкий груз.
 * Наследуется от абстрактного класса Cargo и добавляет информацию о типе хрупкости.
 */
public class FragileCargo extends AbstractCargo {

    private FragileType fragileType;

    /**
     * Конструктор для создания хрупкого груза.
     *
     * @param id          уникальный идентификатор груза
     * @param weight      вес груза в килограммах
     * @param volume      объем груза в кубических метрах
     * @param value       ценность груза
     * @param origin      город отправления
     * @param destination город назначения
     * @param fragileType тип хрупкости (например, стекло, керамика)
     */
    public FragileCargo(Long id, double weight, double volume, double value, String origin,
                        String destination, FragileType fragileType) {
        super(id, weight, volume, value, origin, destination, CargoStatus.NEW);
        this.fragileType = fragileType;
    }

    /**
     * Возвращает строковое представление хрупкого груза, включая тип хрупкости.
     */
    @Override
    public String toString() {
        return super.toString() + ", fragileType=" + fragileType
                + '}';
    }
}
