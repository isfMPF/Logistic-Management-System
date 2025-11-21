package com.dsacademy.util;

import com.dsacademy.model.Graph;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Утилита для загрузки графа из CSV-файла.
 */
public final class GraphFileReader {


    /**
     * Загружает граф из CSV-файла.
     * Ожидается, что каждая строка файла имеет формат: from,to,distance
     * Первая строка (заголовок) пропускается.
     *
     * @param graph объект графа для заполнения
     * @param filename путь к CSV-файлу
     * @return true, если загрузка прошла успешно, false в случае ошибки
     */
    public static boolean loadGraphFromCSV(Graph graph, String filename) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            boolean firstLine = true;

            for (String line : lines) {
                if (firstLine) {
                    firstLine = false; // пропуск заголовка
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String from = parts[0].trim();
                    String to = parts[1].trim();
                    int distance = Integer.parseInt(parts[2].trim());

                    graph.addEdge(from, to, distance);
                }
            }
            return true;

        } catch (IOException e) {
            return false;
        }
    }
}
