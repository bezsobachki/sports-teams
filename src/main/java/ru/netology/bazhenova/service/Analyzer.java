package ru.netology.bazhenova.service;

import ru.netology.bazhenova.model.Team;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * контракт аналитических методов приложения.
 */
public interface Analyzer {

    /** команда с максимальным числом очков (3 за победу, 1 за ничью). */
    double maxPoints();

    /** среднее число забитых голов на команду. */
    double averageGoalsScored();

    /** уникальные города. */
    Set<String> uniqueCities();

    /** команды с забитыми голами выше порога. */
    List<Team> findByGoalsScoredGreaterThan(int threshold);

    /** сумма очков по городам. */
    Map<String, Integer> pointsByCity();
}