package com.dsacademy.repository.impl;

import com.dsacademy.enums.TransportStatus;
import com.dsacademy.model.transport.AbstractTransport;
import com.dsacademy.repository.TransportRepository;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Реализация интерфейса TransportRepository для хранения и управления транспортными средствами в памяти.
 * Использует Map<Long, Transport> для хранения объектов Transport по их уникальному идентификатору.
 */
public class TransportRepositoryImpl implements TransportRepository {

    private final Map<Long, AbstractTransport> transportMap = new HashMap<>();

    /**
     * Сохраняет или обновляет транспортное средство в репозитории.
     *
     * @param transport объект Transport для сохранения
     */
    @Override
    public void save(AbstractTransport transport) {
        transportMap.put(transport.getId(), transport);
    }

    /**
     * Находит транспортное средство по его идентификатору.
     *
     * @param id идентификатор транспорта
     * @return Optional с найденным транспортом или пустой, если не найден
     */
    @Override
    public Optional<AbstractTransport> findById(Long id) {
        return Optional.ofNullable(transportMap.get(id));
    }

    /**
     * Возвращает список всех доступных транспортных средств (со статусом AVAILABLE).
     *
     * @return список доступного транспорта
     */
    @Override
    public List<AbstractTransport> findAvailable() {
        return transportMap.values().stream()
                .filter(transport -> Objects.equals(TransportStatus.AVAILABLE, transport.getStatus()))
                .collect(Collectors.toList());
    }

    /**
     * Возвращает список всех транспортных средств в репозитории.
     *
     * @return список всех транспортных средств
     */
    @Override
    public List<AbstractTransport> findAll() {
        return new ArrayList<>(transportMap.values());
    }

    /**
     * Удаляет транспортное средство по его идентификатору.
     *
     * @param id идентификатор транспорта для удаления
     */
    @Override
    public void deleteById(Long id) {
        transportMap.remove(id);
    }

    /**
     * Проверяет, доступно ли транспортное средство по его идентификатору.
     *
     * @param id идентификатор транспорта
     * @return true, если транспорт существует и его статус AVAILABLE, иначе false
     */
    @Override
    public boolean isAvailable(Long id) {
        AbstractTransport transport = transportMap.get(id);
        return transport != null && transport.getStatus() == TransportStatus.AVAILABLE;
    }
}

