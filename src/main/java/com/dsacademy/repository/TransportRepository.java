package com.dsacademy.repository;

import com.dsacademy.model.transport.AbstractTransport;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для управления сущностями транспорта (Transport).
 * Определяет базовые CRUD операции и методы для проверки доступности транспорта.
 */
public interface TransportRepository {

    /**
     * Сохраняет новый транспорт или обновляет существующий.
     *
     * @param transport транспорт для сохранения
     */
    void save(AbstractTransport transport);

    /**
     * Находит транспорт по его уникальному идентификатору.
     *
     * @param id идентификатор транспорта
     * @return Optional с найденным транспортом или пустой, если не найден
     */
    Optional<AbstractTransport> findById(Long id);

    /**
     * Возвращает список всех доступных для назначения транспортов.
     *
     * @return список доступного транспорта
     */
    List<AbstractTransport> findAvailable();

    /**
     * Возвращает список всех транспортных средств в репозитории.
     *
     * @return список всех транспортов
     */
    List<AbstractTransport> findAll();

    /**
     * Удаляет транспорт по его идентификатору.
     *
     * @param id идентификатор транспорта для удаления
     */
    void deleteById(Long id);

    /**
     * Проверяет, доступен ли транспорт с указанным идентификатором.
     *
     * @param id идентификатор транспорта
     * @return true, если транспорт доступен, иначе false
     */
    boolean isAvailable(Long id);

}
