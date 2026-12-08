package ru.netology.bazhenova;

import ru.netology.bazhenova.io.TeamParser;
import ru.netology.bazhenova.io.TeamReader;
import ru.netology.bazhenova.model.Team;
import ru.netology.bazhenova.repository.TeamRepository;
import ru.netology.bazhenova.service.TeamService;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * точка входа: собирает приложение и запускает сценарий.
 */
public class Main {
    public static void main(String[] args) {
        TeamRepository repository = new TeamRepository();
        TeamReader reader = new TeamReader();
        TeamParser parser = new TeamParser();

        // 1. Чтение и парсинг CSV
        List<String> lines = reader.readLines("teams.csv");
        for (String line : lines) {
            Team team = parser.parseLine(line);
            if (team != null) {
                repository.create(team);
            }
        }

        TeamService service = new TeamService(repository);

        // 2. findAll
        System.out.println("=== findAll ===");
        repository.findAll().forEach(System.out::println);

        // 3. findById
        System.out.println("\n=== findById(T001) ===");
        Team found = repository.findById("T001");
        System.out.println(found);

        // 4. update
        System.out.println("\n=== update(T001) ===");
        if (found != null) {
            found.setWins(found.getWins() + 1);
            repository.update(found);
            System.out.println(repository.findById("T001"));
        }

        // 5. delete
        System.out.println("\n=== delete(T006) ===");
        repository.delete("T006");
        System.out.println("Осталось команд: " + repository.findAll().size());

        // 6. Полиморфные расчёты
        System.out.println("\n=== Расчёты (полиморфизм) ===");
        service.printAllCalculations();

        // 7. Отчёт
        System.out.println("\n=== Отчёт ===");
        StringBuilder report = new StringBuilder();
        report.append(String.format("%-30s : %.2f%n", "Максимум очков", service.maxPoints()));
        report.append(String.format("%-30s : %.2f%n", "Среднее забитых голов", service.averageGoalsScored()));
        report.append(String.format("%-30s : %s%n", "Уникальные города", service.uniqueCities()));
        report.append("Очки по городам:\n");
        for (Map.Entry<String, Integer> e : service.pointsByCity().entrySet()) {
            report.append(String.format("  %-20s : %d%n", e.getKey(), e.getValue()));
        }
        System.out.print(report);

        // 8. Сохранение в файл
        Path out = Path.of("report.txt");
        try (BufferedWriter bw = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            bw.write(report.toString());
        } catch (IOException e) {
            System.err.println("Ошибка записи отчёта: " + e.getMessage());
        }
        System.out.println("\nОтчёт сохранён: " + out.toAbsolutePath());
    }
}