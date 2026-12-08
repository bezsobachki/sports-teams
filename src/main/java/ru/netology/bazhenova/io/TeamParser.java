package ru.netology.bazhenova.io;

import ru.netology.bazhenova.model.Team;

import java.util.regex.Pattern;

/**
 * разбирает одну строку CSV и создаёт объект Team.
 */
public class TeamParser {
    private static final Pattern SEPARATOR = Pattern.compile(";");
    private static final int EXPECTED_FIELDS = 9;

    /**
     * разбирает одну строку CSV и создаёт Team.
     *
     * @param line строка CSV
     * @return объект Team или null, если строка битая
     */
    public Team parseLine(String line) {
        try {
            String[] p = SEPARATOR.split(line);
            if (p.length < EXPECTED_FIELDS) {
                throw new IllegalArgumentException("Ожидалось " + EXPECTED_FIELDS + " полей, получено " + p.length);
            }
            return new Team(
                    p[0].trim(),
                    p[1].trim(),
                    p[2].trim(),
                    Integer.parseInt(p[3].trim()),
                    Integer.parseInt(p[4].trim()),
                    Integer.parseInt(p[5].trim()),
                    Integer.parseInt(p[6].trim()),
                    Integer.parseInt(p[7].trim()),
                    Integer.parseInt(p[8].trim())
            );
        } catch (RuntimeException e) {
            System.err.println("Не удалось разобрать строку: " + line + " — " + e.getMessage());
            return null;
        }
    }
}