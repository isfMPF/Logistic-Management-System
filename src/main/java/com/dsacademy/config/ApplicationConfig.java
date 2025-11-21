package com.dsacademy.config;

import com.dsacademy.app.LogisticManager;
import com.dsacademy.repository.CargoRepository;
import com.dsacademy.repository.TransportRepository;
import com.dsacademy.repository.impl.CargoRepositoryImpl;
import com.dsacademy.repository.impl.TransportRepositoryImpl;
import com.dsacademy.service.CargoService;
import com.dsacademy.service.DeliveryService;
import com.dsacademy.service.TransportService;
import com.dsacademy.service.impl.CargoServiceImpl;
import com.dsacademy.service.impl.DeliveryServiceImpl;
import com.dsacademy.service.impl.TransportServiceImpl;

/**
 * Конфигурационный класс приложения.
 * Создает и предоставляет Singleton экземпляр LogisticManager с настроенными сервисами и репозиториями.
 */
public final class ApplicationConfig {

    private static LogisticManager instance;

    private ApplicationConfig() {
    }

    /**
     * Получает Singleton экземпляр LogisticManager.
     *
     * @return экземпляр LogisticManager
     */
    public static LogisticManager getLogisticManager() {
        if (instance == null) {
            instance = createLogisticManager();
        }
        return instance;
    }

    /**
     * Создает новый экземпляр LogisticManager с инициализированными
     * репозиториями и сервисами.
     *
     * @return новый экземпляр LogisticManager
     */
    private static LogisticManager createLogisticManager() {

        CargoRepository cargoRepository = new CargoRepositoryImpl();
        TransportRepository transportRepository = new TransportRepositoryImpl();
        CargoService cargoService = new CargoServiceImpl(cargoRepository);
        TransportService transportService = new TransportServiceImpl(transportRepository);
        DeliveryService deliveryService = new DeliveryServiceImpl("cities.csv");

        return new LogisticManager(cargoService, transportService, deliveryService);
    }
}
