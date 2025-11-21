package com.dsacademy;

import com.dsacademy.app.LogisticManager;
import com.dsacademy.config.ApplicationConfig;
import com.dsacademy.enums.FragileType;
import com.dsacademy.enums.TransportStatus;
import com.dsacademy.model.cargo.*;
import com.dsacademy.model.transport.RefrigeratedTruck;
import com.dsacademy.model.transport.Truck;
import com.dsacademy.model.transport.Van;

import java.time.LocalDate;

/**
 * Главный класс приложения для демонстрации работы системы логистики.
 * <p>
 * Создаются грузы и транспорт, затем грузы обрабатываются системой,
 * назначается транспорт для маршрутов и выводятся итоговые маршруты с грузами.
 */
public class Main {

    /**
     * Точка входа в приложение.
     * <p>
     * 1. Получает экземпляр LogisticManager из конфигурации приложения.
     * 2. Создает транспортные средства и грузы различных типов.
     * 3. Сохраняет грузы и транспорт в систему.
     * 4. Обрабатывает грузы для распределения по маршрутам.
     * 5. Назначает доступный транспорт для всех маршрутов.
     * 6. Выводит на экран итоговые маршруты с назначенными грузами и транспортом.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {

        LogisticManager manager = ApplicationConfig.getLogisticManager();

        Van transport1 = new Van(1L, "Газель", 250, 90, 11, 65, TransportStatus.AVAILABLE);
        Truck transport2 = new Truck(2L, "MAN", 5000, 1000, 11, 65, TransportStatus.AVAILABLE);
        RefrigeratedTruck transport3 = new RefrigeratedTruck(3L, "Ford", 3000, 500, 11, 65, TransportStatus.AVAILABLE);

        PerishableCargo cargo1 = new PerishableCargo(1L, 100, 2, 100, "Москва", "Иркутск", LocalDate.now());
        FragileCargo cargo2 = new FragileCargo(2L, 100, 3, 45, "Москва", "Омск", FragileType.CERAMIC);
        StandardCargo cargo3 = new StandardCargo(3L, 100, 1, 50, "Москва", "Омск");
        StandardCargo cargo4 = new StandardCargo(4L, 50, 5, 88, "Москва", "Казань");
        StandardCargo cargo5 = new StandardCargo(5L, 100, 6, 1000, "Москва", "Краснодар");
        StandardCargo cargo6 = new StandardCargo(6L, 50, 6, 1000, "Москва", "Волгоград");
        StandardCargo cargo7 = new StandardCargo(7L, 100, 6, 1000, "Москва", "Воронеж");
        OversizedCargo cargo8 = new OversizedCargo(8L, 100, 500, 1000, "Омск", "Владивосток");

        manager.saveCargo(cargo1);
        manager.saveCargo(cargo2);
        manager.saveCargo(cargo3);
        manager.saveCargo(cargo4);
        manager.saveCargo(cargo5);
        manager.saveCargo(cargo6);
        manager.saveCargo(cargo7);
        manager.saveCargo(cargo8);

        manager.saveTransport(transport1);
        manager.saveTransport(transport2);
        manager.saveTransport(transport3);

        manager.processCargo(cargo1);
        manager.processCargo(cargo2);
        manager.processCargo(cargo3);
        manager.processCargo(cargo4);
        manager.processCargo(cargo5);
        manager.processCargo(cargo6);
        manager.processCargo(cargo7);
        manager.processCargo(cargo8);

        manager.assignTransportToAllRoutes();
        manager.printAllRoutes();
    }
}
