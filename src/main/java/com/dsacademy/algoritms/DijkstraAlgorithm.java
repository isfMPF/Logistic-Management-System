package com.dsacademy.algoritms;

import com.dsacademy.model.Graph;
import com.dsacademy.util.DijkstraResult;

import java.util.*;

/**
 * Реализация алгоритма Дейкстры для поиска кратчайших путей
 * от одной вершины до всех остальных вершин в графе.
 */
public class DijkstraAlgorithm {

    /**
     * Вычисляет кратчайшие пути от указанной стартовой вершины
     * до всех остальных вершин в графе.
     *
     * @param graph граф, содержащий вершины и взвешенные рёбра
     * @param start имя стартовой вершины
     * @return объект {@link DijkstraResult}, содержащий:
     *         - карту расстояний до всех вершин {@code dist}
     *         - карту родителей для восстановления пути {@code parent}
     */
    public static DijkstraResult shortestPath(Graph graph, String start) {

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        Set<String> visited = new HashSet<>();

        for (String v : graph.vertices()) {
            dist.put(v, Integer.MAX_VALUE);
        }
        dist.put(start, 0);

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            if (visited.contains(current)) {
                continue;
            }
            visited.add(current);

            for (Map.Entry<String, Integer> entry : graph.getNeighbors(current).entrySet()) {
                String next = entry.getKey();
                int weight = entry.getValue();

                int newDist = dist.get(current) + weight;

                if (newDist < dist.get(next)) {
                    dist.put(next, newDist);
                    parent.put(next, current);
                    pq.add(next);
                }
            }
        }

        return new DijkstraResult(dist, parent);
    }
}
