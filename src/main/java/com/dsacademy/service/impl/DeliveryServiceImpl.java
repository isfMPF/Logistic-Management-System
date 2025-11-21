package com.dsacademy.service.impl;

import com.dsacademy.algoritms.DijkstraAlgorithm;
import com.dsacademy.exceptions.RouteNotFoundException;
import com.dsacademy.model.Graph;
import com.dsacademy.model.Route;
import com.dsacademy.model.cargo.AbstractCargo;
import com.dsacademy.model.transport.AbstractTransport;
import com.dsacademy.service.DeliveryService;
import com.dsacademy.util.DijkstraResult;
import com.dsacademy.util.GraphFileReader;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Реализация сервиса доставки грузов.
 * Предоставляет методы поиска оптимального маршрута и оптимизации загрузки транспорта.
 */
public class DeliveryServiceImpl implements DeliveryService {

    private final Graph graph;

    /**
     * Загружает граф городов из CSV файла.
     *
     * @param csvFilePath путь к CSV файлу с графом городов
     * @throws RuntimeException если граф не удалось загрузить
     */
    public DeliveryServiceImpl(String csvFilePath) {
        this.graph = new Graph();
        boolean loaded = GraphFileReader.loadGraphFromCSV(graph, csvFilePath);
        if (!loaded) {
            throw new RuntimeException("Ошибка при загрузке графа из CSV: " + csvFilePath);
        }
    }

    /**
     * Находит оптимальный маршрут между городами origin и destination.
     *
     * @param origin      город отправления
     * @param destination город назначения
     * @return объект Route с рассчитанными промежуточными точками и общей дистанцией
     * @throws IllegalArgumentException если один из городов отсутствует в графе
     * @throws RouteNotFoundException   если маршрут не найден
     */
    @Override
    public Route findOptimalRoute(String origin, String destination) {
        if (!graph.vertices().contains(origin) || !graph.vertices().contains(destination)) {
            throw new IllegalArgumentException("Один из городов не найден в графе");
        }

        DijkstraResult result = DijkstraAlgorithm.shortestPath(graph, origin);
        int distance = result.getDistance(destination);

        if (distance == Integer.MAX_VALUE) {
            throw new RouteNotFoundException("Маршрут от " + origin + " до " + destination + " не найден");
        }

        Map<String, Integer> fullPathMap = result.buildPathWithDistances(destination);

        Map<String, Integer> waypoints = new LinkedHashMap<>(fullPathMap);
        waypoints.remove(origin);
        waypoints.remove(destination);

        return new Route(origin, destination, waypoints, distance);
    }

    /**
     * Оптимизирует загрузку транспорта, выбирая наиболее ценные грузы,
     * которые помещаются в транспорт по весу и объему.
     *
     * @param transport транспорт для загрузки
     * @param cargos    список грузов для выбора
     * @return список выбранных грузов
     * @throws IllegalArgumentException если transport или cargos равны null
     */
    @Override
    public List<AbstractCargo> optimizeLoad(AbstractTransport transport, List<AbstractCargo> cargos) {
        if (transport == null || cargos == null) {
            throw new IllegalArgumentException("Transport и cargos не могут быть null");
        }

        List<AbstractCargo> selected = new ArrayList<>();
        double remainingWeight = transport.getLoadCapacity();
        double remainingVolume = transport.getMaxVolume();

        List<AbstractCargo> sorted = cargos.stream()
                .sorted((c1, c2) -> Double.compare(c2.getValue(), c1.getValue()))
                .collect(Collectors.toList());

        for (AbstractCargo cargo : sorted) {
            if (cargo.getWeight() <= remainingWeight && cargo.getVolume() <= remainingVolume) {
                selected.add(cargo);
                remainingWeight -= cargo.getWeight();
                remainingVolume -= cargo.getVolume();
            }
        }

        return selected;
    }
}
