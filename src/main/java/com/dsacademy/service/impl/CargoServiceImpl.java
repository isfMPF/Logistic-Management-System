package com.dsacademy.service.impl;

import com.dsacademy.exceptions.CargoNotFoundException;
import com.dsacademy.exceptions.DuplicateItemException;
import com.dsacademy.model.cargo.AbstractCargo;
import com.dsacademy.repository.CargoRepository;
import com.dsacademy.service.CargoService;
import com.dsacademy.util.CargoValidator;

import java.util.List;

/**
 * Реализация сервиса для управления грузами.
 * Обеспечивает создание, получение, удаление и фильтрацию грузов.
 */
public class CargoServiceImpl implements CargoService {

    private final CargoRepository repository;

    /**
     * Конструктор с параметром.
     *
     * @param repository репозиторий для работы с грузами
     */
    public CargoServiceImpl(CargoRepository repository) {
        this.repository = repository;
    }

    /**
     * Сохраняет новый груз в репозитории.
     * Валидирует объект и проверяет уникальность ID.
     *
     * @param cargo груз для создания
     * @throws DuplicateItemException если груз с таким ID уже существует
     * @throws IllegalArgumentException если груз невалиден
     */
    @Override
    public void createCargo(AbstractCargo cargo) {
        CargoValidator.validate(cargo);
        if (repository.existsById(cargo.getId())) {
            throw new DuplicateItemException("Груз с таким ID уже существует");
        }
        repository.save(cargo);
    }

    /**
     * Получает груз по идентификатору.
     *
     * @param id идентификатор груза
     * @return объект Cargo
     * @throws CargoNotFoundException если груз не найден
     * @throws IllegalArgumentException если id меньше или равно 0
     */
    @Override
    public AbstractCargo getCargoById(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id груза не может быть ноль или отрицательным");
        }
        return repository.findById(id)
                .orElseThrow(() -> new CargoNotFoundException("Груз с ID " + id + " не найден"));
    }

    /**
     * Возвращает список всех грузов.
     *
     * @return список всех грузов
     */
    @Override
    public List<AbstractCargo> getAllCargos() {
        return repository.findAll();
    }

    /**
     * Возвращает список всех грузов со статусом NEW.
     *
     * @return список новых грузов
     */
    @Override
    public List<AbstractCargo> getAllNewCargos() {
        return repository.findAllNew();
    }

    /**
     * Удаляет груз по идентификатору.
     *
     * @param id идентификатор груза
     * @throws IllegalArgumentException если id меньше или равно 0
     */
    @Override
    public void removeCargo(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID груза не может быть ноль или отрицательным");
        }
        repository.deleteById(id);
    }

    /**
     * Получает список грузов по пункту назначения.
     *
     * @param destination пункт назначения
     * @return список грузов
     * @throws IllegalArgumentException если destination пустой или null
     */
    @Override
    public List<AbstractCargo> getCargosByDestination(String destination) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Пункт назначения не должно быть пустым");
        }
        return repository.findByDestination(destination);
    }
}
