package ru.netology.bazhenova.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * читает CSV-файл из resources построчно и возвращает список непустых строк (без заголовка).
 */
public class TeamReader {

    /**
     * читает файл из resources по имени.
     *
     * @param resourceName имя файла в resources
     * @return список строк CSV без заголовка
     */
    public List<String> readLines(String resourceName) {
        List<String> lines = new ArrayList<>();
        InputStream is = getClass().getClassLoader().getResourceAsStream(resourceName);
        if (is == null) {
            System.err.println("Ресурс не найден: " + resourceName);
            return lines;
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue; // пропускаем заголовок
                }
                if (!line.isBlank()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }
        return lines;
    }
}