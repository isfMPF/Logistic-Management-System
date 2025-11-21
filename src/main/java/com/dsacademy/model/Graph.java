package com.dsacademy.model;

import java.util.*;

/**
 * Представляет неориентированный граф с вершинами и ребрами с весами (расстояниями).
 * Используется для построения маршрутов и вычисления кратчайшего пути.
 */
public class Graph {

    private final Map<String, Map<String, Integer>> adjacencyList = new HashMap<>();

    /**
     * Добавляет ребро между двумя вершинами с указанным весом.
     * Если вершины отсутствуют, они будут созданы автоматически.
     *
     * @param from     название первой вершины
     * @param to       название второй вершины
     * @param distance вес ребра (например, расстояние между городами)
     */
    public void addEdge(String from, String to, int distance) {
        adjacencyList.computeIfAbsent(from, k -> new HashMap<>()).put(to, distance);
        adjacencyList.computeIfAbsent(to, k -> new HashMap<>()).put(from, distance);
    }

    /**
     * Возвращает соседние вершины и веса ребер для указанной вершины.
     *
     * @param v название вершины
     * @return карта соседних вершин с весами ребер
     */
    public Map<String, Integer> getNeighbors(String v) {
        return adjacencyList.getOrDefault(v, Collections.emptyMap());
    }

    /**
     * Возвращает все вершины графа.
     *
     * @return множество названий всех вершин
     */
    public Set<String> vertices() {
        return adjacencyList.keySet();
    }
}
