package com.dsacademy.service;

import com.dsacademy.model.transport.AbstractTransport;

import java.util.List;

/**
 * Сервис для управления транспортными средствами.
 * Предоставляет методы для создания, получения, удаления транспорта и проверки его доступности.
 */
public interface TransportService {

    /**
     * Сохраняет транспорт в репозитории.
     *
     * @param transport транспорт для сохранения
     */
    void createTransport(AbstractTransport transport);

    /**
     * Получает транспорт по идентификатору.
     *
     * @param id идентификатор транспорта
     * @return объект Transport
     */
    AbstractTransport getTransportById(Long id);

    /**
     * Возвращает список всех транспортных средств.
     *
     * @return список транспорта
     */
    List<AbstractTransport> getAllTransports();

    /**
     * Удаляет транспорт по идентификатору.
     *
     * @param id идентификатор транспорта
     */
    void removeTransport(Long id);

    /**
     * Проверяет, доступен ли транспорт для загрузки.
     *
     * @param id идентификатор транспорта
     * @return true, если транспорт доступен для загрузки, иначе false
     */
    boolean isAvailableToLoad(Long id);

    /**
     * Возвращает список всех доступных транспортных средств.
     *
     * @return список доступного транспорта
     */
    List<AbstractTransport> getAvailableTransport();
}

