package com.dsacademy.util;

import java.util.*;

/**
 * Результат выполнения алгоритма Дейкстры.
 * Содержит информацию о кратчайших расстояниях до вершин и родительских вершинах для восстановления пути.
 */
public class DijkstraResult {

    private Map<String, Integer> distances;
    private Map<String, String> parents;

    /**
     * Создает объект результата алгоритма Дейкстры.
     *
     * @param distances карта вершин и их кратчайших расстояний от начальной вершины
     * @param parents карта вершин и их родительских вершин для восстановления пути
     */
    public DijkstraResult(Map<String, Integer> distances, Map<String, String> parents) {
        this.distances = distances;
        this.parents = parents;
    }

    /**
     * Получает кратчайшее расстояние до указанной вершины.
     *
     * @param target целевая вершина
     * @return расстояние до вершины, или Integer.MAX_VALUE, если путь не найден
     */
    public int getDistance(String target) {
        return distances.getOrDefault(target, Integer.MAX_VALUE);
    }

    /**
     * Восстанавливает путь от начальной вершины до целевой.
     *
     * @param target целевая вершина
     * @return список вершин на пути от начальной до целевой
     */
    public List<String> buildPath(String target) {
        List<String> path = new ArrayList<>();

        String current = target;
        while (current != null) {
            path.add(current);
            current = parents.get(current);
        }

        Collections.reverse(path);
        return path;
    }

    /**
     * Восстанавливает путь с кратчайшими расстояниями для каждой вершины.
     *
     * @param target целевая вершина
     * @return карта вершин и их расстояний вдоль пути
     */
    public Map<String, Integer> buildPathWithDistances(String target) {
        List<String> path = buildPath(target);

        Map<String, Integer> result = new LinkedHashMap<>();

        for (String city : path) {
            result.put(city, distances.get(city));
        }

        return result;
    }
}
