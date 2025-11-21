package com.dsacademy.service.impl;

import com.dsacademy.exceptions.TransportNotFoundException;
import com.dsacademy.model.transport.AbstractTransport;
import com.dsacademy.repository.TransportRepository;
import com.dsacademy.service.TransportService;
import com.dsacademy.util.TransportValidator;

import java.util.List;

/**
 * Реализация сервиса управления транспортом.
 * Предоставляет методы для создания, получения, удаления и проверки доступности транспорта.
 */
public class TransportServiceImpl implements TransportService {

    private final TransportRepository repository;

    /**
     * Конструктор сервиса транспорта.
     *
     * @param repository репозиторий для хранения объектов Transport
     */
    public TransportServiceImpl(TransportRepository repository) {
        this.repository = repository;
    }

    /**
     * Сохраняет транспорт в репозитории после валидации.
     *
     * @param transport объект транспорта
     */
    @Override
    public void createTransport(AbstractTransport transport) {
        TransportValidator.validate(transport);
        repository.save(transport);
    }

    /**
     * Получает транспорт по ID.
     *
     * @param id идентификатор транспорта
     * @return объект транспорта
     * @throws IllegalArgumentException    если ID <= 0
     * @throws TransportNotFoundException если транспорт с таким ID не найден
     */
    @Override
    public AbstractTransport getTransportById(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID транспорта не может быть ноль или отрицательным");
        }
        return repository.findById(id)
                .orElseThrow(() -> new TransportNotFoundException("Транспорт с ID " + id + " не найден"));
    }

    /**
     * Получает список всех транспортов.
     *
     * @return список транспортов
     */
    @Override
    public List<AbstractTransport> getAllTransports() {
        return repository.findAll();
    }

    /**
     * Удаляет транспорт по ID.
     *
     * @param id идентификатор транспорта
     * @throws IllegalArgumentException если ID <= 0
     */
    @Override
    public void removeTransport(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID транспорта не может быть ноль или отрицательным");
        }
        repository.deleteById(id);
    }

    /**
     * Проверяет, доступен ли транспорт для загрузки.
     *
     * @param id идентификатор транспорта
     * @return true, если транспорт доступен
     * @throws IllegalArgumentException если ID <= 0
     */
    @Override
    public boolean isAvailableToLoad(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID транспорта не может быть ноль или отрицательным");
        }
        return repository.isAvailable(id);
    }

    /**
     * Получает список всех доступных транспортов.
     *
     * @return список доступного транспорта
     */
    @Override
    public List<AbstractTransport> getAvailableTransport() {
        return repository.findAvailable();
    }
}
