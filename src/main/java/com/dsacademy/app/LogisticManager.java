package com.dsacademy.app;

import com.dsacademy.enums.CargoStatus;
import com.dsacademy.enums.TransportStatus;
import com.dsacademy.model.Route;
import com.dsacademy.model.cargo.AbstractCargo;
import com.dsacademy.model.transport.AbstractTransport;
import com.dsacademy.service.CargoService;
import com.dsacademy.service.DeliveryService;
import com.dsacademy.service.TransportService;

import java.util.*;
import java.util.stream.Collectors;


/**
 * Менеджер логистики: управление грузами, транспортом и маршрутами.
 * Отвечает за:
 * - сохранение грузов и транспорта,
 * - распределение грузов по маршрутам,
 * - назначение транспорта на маршруты,
 * - расчет стоимости доставки.
 */
public class LogisticManager {

    private final CargoService cargoService;
    private final TransportService transportService;
    private final DeliveryService deliveryService;
    private final Map<Route, List<AbstractCargo>> allRouteCargoMap = new LinkedHashMap<>();


    /**
     * Конструктор менеджера логистики.
     *
     * @param cargoService   сервис для работы с грузами
     * @param transportService сервис для работы с транспортом
     * @param deliveryService сервис для расчета маршрутов и оптимизации загрузки
     */
    public LogisticManager(CargoService cargoService,
                           TransportService transportService,
                           DeliveryService deliveryService) {
        this.cargoService = cargoService;
        this.transportService = transportService;
        this.deliveryService = deliveryService;
    }

    /**
     * Сохраняет груз в репозитории.
     *
     * @param cargo груз для сохранения
     */
    public void saveCargo(AbstractCargo cargo) {
        cargoService.createCargo(cargo);
    }

    /**
     * Сохраняет транспорт в репозитории.
     *
     * @param transport транспорт для сохранения
     */
    public void saveTransport(AbstractTransport transport) {
        transportService.createTransport(transport);
    }

    /**
     * Получает все грузы со статусом NEW.
     *
     * @return список новых грузов
     */
    public List<AbstractCargo> getAllNewCargos() {
        return cargoService.getAllNewCargos();
    }




    /**
     * Обрабатывает груз: определяет подходящий маршрут и добавляет его в карту маршрутов.
     * <p>
     * Сначала проверяет, существует ли уже маршрут из точки отправления в пункт назначения
     * (или через промежуточный город). Если такой маршрут найден, груз добавляется в него.
     * В противном случае запускается алгоритм поиска оптимального маршрута
     * (это происходит редко, только при отсутствии подходящего маршрута).
     *
     * @param cargo груз для обработки
     */
    public void processCargo(AbstractCargo cargo) {
        Route assignedRoute = null;

        for (Route route : allRouteCargoMap.keySet()) {
            if (route.getOrigin().equals(cargo.getOrigin())
                    && route.getDestination().equals(cargo.getDestination())) {
                assignedRoute = route;
                break;
            } else if (route.getOrigin().equals(cargo.getOrigin())
                    && route.getWaypoints().containsKey(cargo.getDestination())) {
                assignedRoute = route;
                break;
            }
        }

        if (assignedRoute == null) {
            assignedRoute = deliveryService.findOptimalRoute(cargo.getOrigin(), cargo.getDestination());
        }

        allRouteCargoMap.computeIfAbsent(assignedRoute, r -> new ArrayList<>()).add(cargo);
    }


    /**
     * Рассчитывает стоимость доставки для отдельного груза на заданном маршруте и транспорте.
     * Учитывается вес, объем и расстояние до пункта назначения.
     *
     * @param cargo груз, для которого рассчитывается стоимость
     * @param transport транспорт, на котором будет перевозка
     * @param route маршрут доставки
     */

    private void calculateDeliveryCostForCargo(AbstractCargo cargo, AbstractTransport transport, Route route) {
        if (cargo == null || transport == null || route == null) {
            return;
        }

        double distance = 0;

        if (route.getDestination().equals(cargo.getDestination())) {
            distance = route.getTotalDistance();
        } else if (route.getWaypoints().containsKey(cargo.getDestination())) {
            distance = route.getWaypoints().get(cargo.getDestination());
        } else {
            System.out.println("Невозможно рассчитать расстояние для груза " + cargo.getId());
            return;
        }

        double baseCost = transport.getCostPerKm() * distance;
        double weightFactor = cargo.getWeight() / transport.getLoadCapacity();
        double volumeFactor = cargo.getVolume() / transport.getMaxVolume();
        double cost = baseCost * Math.max(weightFactor, volumeFactor);

        cargo.setDeliveryCost(Math.max(cost, 1000.0));
    }


    /**
     * Выводит на консоль все маршруты и грузы по маршрутам.
     * Печатает список маршрутов с указанием всех грузов.
     */
    public void printAllRoutes() {
        System.out.println("=== Итоговые маршруты ===");

        for (Map.Entry<Route, List<AbstractCargo>> entry : allRouteCargoMap.entrySet()) {

            Route route = entry.getKey();
            List<AbstractCargo> cargos = entry.getValue();

            StringBuilder sb = new StringBuilder();
            sb.append("Маршрут: ").append(route.getOrigin());

            for (String city : route.getWaypoints().keySet()) {
                sb.append(" -> ").append(city);
            }
            sb.append(" -> ").append(route.getDestination());

            System.out.println(sb);
            String cargoList = cargos.stream()
                    .map(c -> c.getId() + "(" + c.getDestination() + ")")
                    .collect(Collectors.joining(", "));


            System.out.println("Грузы: " + cargoList);
            for (AbstractCargo c : cargos) {
                System.out.println(c);
            }
            System.out.println("------------------------");
        }
    }

    /**
     * Назначает доступный транспорт для всех маршрутов.
     */
    public void assignTransportToAllRoutes() {
        List<AbstractTransport> availableTransports = new ArrayList<>(transportService.getAvailableTransport());
        if (availableTransports.isEmpty()) {
            System.out.println("Нет доступного транспорта для маршрутов");
            return;
        }

        for (Map.Entry<Route, List<AbstractCargo>> entry : allRouteCargoMap.entrySet()) {
            Route route = entry.getKey();
            List<AbstractCargo> cargos = entry.getValue();

            boolean assigned = false;

            Iterator<AbstractTransport> it = availableTransports.iterator();
            while (it.hasNext()) {
                AbstractTransport transport = it.next();
                if (assignTransportToRoute(route, cargos, transport)) {
                    assigned = true;
                    transport.setStatus(TransportStatus.IN_TRANSIT);
                    it.remove();
                    break;
                }
            }

            if (!assigned) {
                System.out.println("Не удалось назначить транспорт для маршрута: "
                        + route.getOrigin() + " -> " + route.getDestination());
            }
        }
    }


    /**
     * Назначает конкретный транспорт на указанный маршрут.
     * Если груз не помещается полностью, выполняется оптимизация загрузки.
     * Вычисляет стоимость доставки для каждого назначенного груза и меняет статус груза на ASSIGNED.
     *
     * @param route маршрут, для которого назначается транспорт
     * @param cargos список грузов маршрута
     * @param transport транспорт для назначения
     * @return true, если транспорт назначен хотя бы на один груз, иначе false
     */
    public boolean assignTransportToRoute(Route route, List<AbstractCargo> cargos, AbstractTransport transport) {
        System.out.println("Проверяем маршрут: " + route.getOrigin() + " -> " + route.getDestination());

        double totalWeight = cargos.stream().mapToDouble(AbstractCargo::getWeight).sum();
        double totalVolume = cargos.stream().mapToDouble(AbstractCargo::getVolume).sum();

        List<AbstractCargo> assignedCargos;

        if (totalWeight <= transport.getLoadCapacity() && totalVolume <= transport.getMaxVolume()) {
            assignedCargos = new ArrayList<>(cargos);
            System.out.println("Все грузы маршрута помещаются. Транспорт назначен всем.");
        } else {
            System.out.println("Грузы не помещаются. Запуск optimizeLoad()...");
            assignedCargos = deliveryService.optimizeLoad(transport, cargos);
            System.out.printf("Назначено грузов после оптимизации: %d из %d%n", assignedCargos.size(), cargos.size());
        }

        if (!assignedCargos.isEmpty()) {
            allRouteCargoMap.put(route, assignedCargos);
            for (AbstractCargo cargo : assignedCargos) {
                calculateDeliveryCostForCargo(cargo, transport, route);
                cargo.setStatus(CargoStatus.ASSIGNED);
            }

            return true;
        } else {
            System.out.println("Нет грузов, которые можно назначить на маршрут " + route);
            return false;
        }
    }

}
