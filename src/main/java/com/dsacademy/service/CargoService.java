package com.dsacademy.service;

import com.dsacademy.model.cargo.AbstractCargo;

import java.util.List;

/**
 * Сервис для управления грузами.
 * Определяет операции по созданию, получению, удалению и фильтрации грузов.
 */
public interface CargoService {

    /**
     * Создает и сохраняет новый груз.
     *
     * @param cargo объект Cargo для сохранения
     */
    void createCargo(AbstractCargo cargo);

    /**
     * Получает груз по его идентификатору.
     *
     * @param id идентификатор груза
     * @return объект Cargo с заданным id
     */
    AbstractCargo getCargoById(Long id);

    /**
     * Возвращает список всех грузов.
     *
     * @return список всех объектов Cargo
     */
    List<AbstractCargo> getAllCargos();

    /**
     * Возвращает список всех новых грузов со статусом NEW.
     *
     * @return список новых грузов
     */
    List<AbstractCargo> getAllNewCargos();

    /**
     * Удаляет груз по его идентификатору.
     *
     * @param id идентификатор груза для удаления
     */
    void removeCargo(Long id);

    /**
     * Возвращает список грузов, предназначенных для указанного пункта назначения.
     *
     * @param destination пункт назначения
     * @return список грузов с заданным пунктом назначения
     */
    List<AbstractCargo> getCargosByDestination(String destination);
}

