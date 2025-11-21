package com.dsacademy.repository;

import com.dsacademy.enums.CargoStatus;
import com.dsacademy.model.cargo.AbstractCargo;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для управления сущностями грузов (Cargo).
 * Определяет основные CRUD операции и поиск по статусу или пункту назначения.
 */
public interface CargoRepository {

    /**
     * Сохраняет новый груз или обновляет существующий.
     *
     * @param cargo груз для сохранения
     */
    void save(AbstractCargo cargo);

    /**
     * Находит груз по его уникальному идентификатору.
     *
     * @param id идентификатор груза
     * @return Optional с найденным грузом или пустой, если не найден
     */
    Optional<AbstractCargo> findById(Long id);

    /**
     * Возвращает список всех грузов в репозитории.
     *
     * @return список всех грузов
     */
    List<AbstractCargo> findAll();

    /**
     * Возвращает список всех грузов со статусом NEW.
     *
     * @return список новых грузов
     */
    List<AbstractCargo> findAllNew();

    /**
     * Возвращает список грузов с указанным статусом.
     *
     * @param status статус груза
     * @return список грузов с данным статусом
     */
    List<AbstractCargo> findAllByStatus(CargoStatus status);

    /**
     * Удаляет груз по его идентификатору.
     *
     * @param id идентификатор груза для удаления
     */
    void deleteById(Long id);

    /**
     * Проверяет, существует ли груз с указанным идентификатором.
     *
     * @param id идентификатор груза
     * @return true, если груз существует, иначе false
     */
    boolean existsById(Long id);

    /**
     * Находит все грузы с заданным пунктом назначения.
     *
     * @param destination пункт назначения
     * @return список грузов, следующих в указанное место
     */
    List<AbstractCargo> findByDestination(String destination);

}
