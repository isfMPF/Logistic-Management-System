package com.dsacademy.model;

import lombok.Getter;

import java.util.Map;
import java.util.Objects;
/**
 * Класс, представляющий маршрут доставки.
 * Содержит исходный город, конечный город, промежуточные точки и общую длину маршрута.
 */
@Getter
public class Route {
    private String origin;
    private String destination;
    private Map<String, Integer> waypoints;
    private int totalDistance;

    /**
     * Конструктор с параметрами.
     *
     * @param origin        исходный город маршрута
     * @param destination   конечный город маршрута
     * @param waypoints     карта промежуточных точек и расстояний до них
     * @param totalDistance общая длина маршрута
     */
    public Route(String origin, String destination,
                 Map<String, Integer> waypoints, int totalDistance) {
        this.origin = origin;
        this.destination = destination;
        this.waypoints = waypoints;
        this.totalDistance = totalDistance;
    }


    /**
     * Возвращает строковое представление маршрута.
     *
     * @return строка с информацией об исходном городе, конечном городе,
     * промежуточных точках и общей длине маршрута
     */
    @Override
    public String toString() {
        return "Route{"
                + "origin='" + origin + '\''
                + ", destination='" + destination + '\''
                + ", waypoints=" + waypoints
                + ", totalDistance=" + totalDistance
                + '}';
    }

    /**
     * Сравнивает этот маршрут с другим объектом на равенство.
     * Маршруты считаются равными, если совпадают исходный город,
     * конечный город и карта промежуточных точек.
     *
     * @param o объект для сравнения
     * @return true, если объекты равны, иначе false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Route)) {
            return false;
        }
        Route route = (Route) o;
        return Objects.equals(origin, route.origin)
                && Objects.equals(destination, route.destination)
                && Objects.equals(waypoints, route.waypoints);
    }

    /**
     * Возвращает хэш-код маршрута.
     * Используется совместно с equals для корректной работы хэш-структур данных.
     *
     * @return хэш-код маршрута
     */
    @Override
    public int hashCode() {
        return Objects.hash(origin, destination, waypoints);
    }



}
