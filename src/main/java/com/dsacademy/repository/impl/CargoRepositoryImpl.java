package com.dsacademy.repository.impl;


import com.dsacademy.enums.CargoStatus;
import com.dsacademy.model.cargo.AbstractCargo;
import com.dsacademy.repository.CargoRepository;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Реализация интерфейса CargoRepository для хранения и управления грузами в памяти.
 * Использует Map<Long, Cargo> для хранения объектов Cargo по их уникальному идентификатору.
 */
public class CargoRepositoryImpl implements CargoRepository {

    private final Map<Long, AbstractCargo> cargos = new HashMap<>();

    /**
     * Сохраняет или обновляет груз в репозитории.
     *
     * @param cargo объект Cargo для сохранения
     */
    @Override
    public void save(AbstractCargo cargo) {
        cargos.put(cargo.getId(), cargo);
    }

    /**
     * Находит груз по его идентификатору.
     *
     * @param id идентификатор груза
     * @return Optional с найденным грузом или пустой, если не найден
     */
    @Override
    public Optional<AbstractCargo> findById(Long id) {
        return Optional.ofNullable(cargos.get(id));
    }

    /**
     * Возвращает список всех грузов в репозитории.
     *
     * @return список всех грузов
     */
    @Override
    public List<AbstractCargo> findAll() {
        return new ArrayList<>(cargos.values());
    }

    /**
     * Возвращает список всех грузов со статусом NEW.
     *
     * @return список новых грузов
     */
    @Override
    public List<AbstractCargo> findAllNew() {
        return cargos.values().stream()
                .filter(c -> Objects.equals(CargoStatus.NEW, c.getStatus()))
                .collect(Collectors.toList());
    }

    /**
     * Возвращает список грузов по указанному статусу.
     *
     * @param status статус груза
     * @return список грузов с указанным статусом
     */
    @Override
    public List<AbstractCargo> findAllByStatus(CargoStatus status) {
        return cargos.values().stream()
                .filter(cargo -> Objects.equals(cargo.getStatus(), status))
                .collect(Collectors.toList());
    }

    /**
     * Удаляет груз по его идентификатору.
     *
     * @param id идентификатор груза для удаления
     */
    @Override
    public void deleteById(Long id) {
        cargos.remove(id);
    }

    /**
     * Возвращает список грузов с указанным пунктом назначения.
     *
     * @param destination пункт назначения
     * @return список грузов с указанным пунктом назначения
     */
    @Override
    public List<AbstractCargo> findByDestination(String destination) {
        return cargos.values().stream()
                .filter(cargo -> Objects.equals(cargo.getDestination(), destination))
                .collect(Collectors.toList());
    }

    /**
     * Проверяет, существует ли груз с указанным идентификатором.
     *
     * @param id идентификатор груза
     * @return true, если груз существует, иначе false
     */
    @Override
    public boolean existsById(Long id) {
        return cargos.containsKey(id);
    }
}
