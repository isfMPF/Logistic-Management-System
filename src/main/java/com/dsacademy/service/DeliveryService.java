package com.dsacademy.service;

import com.dsacademy.model.Route;
import com.dsacademy.model.cargo.AbstractCargo;
import com.dsacademy.model.transport.AbstractTransport;

import java.util.List;

/**
 * Сервис для управления доставкой грузов.
 * Предоставляет методы для поиска оптимального маршрута и оптимизации загрузки транспорта.
 */
public interface DeliveryService {

    /**
     * Находит оптимальный маршрут между двумя городами.
     *
     * @param origin      город отправления
     * @param destination город назначения
     * @return объект Route, представляющий оптимальный маршрут
     */
    Route findOptimalRoute(String origin, String destination);

    /**
     * Оптимизирует загрузку транспорта, выбирая грузы так, чтобы вместимость и объём не были превышены.
     *
     * @param transport транспорт, на который назначается груз
     * @param cargos    список доступных грузов
     * @return список грузов, которые можно загрузить на транспорт
     */
    List<AbstractCargo> optimizeLoad(AbstractTransport transport, List<AbstractCargo> cargos);
}

