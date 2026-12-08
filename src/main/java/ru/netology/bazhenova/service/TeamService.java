package ru.netology.bazhenova.service;

import ru.netology.bazhenova.calculation.AverageCalc;
import ru.netology.bazhenova.calculation.Calculation;
import ru.netology.bazhenova.calculation.MaxCalc;
import ru.netology.bazhenova.model.Team;
import ru.netology.bazhenova.repository.TeamRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * реализация Analyzer. Делегирует расчёты наследникам Calculation<Double>.
 */
public class TeamService implements Analyzer {
    private static final int WIN_POINTS = 3;
    private static final int DRAW_POINTS = 1;

    private final TeamRepository repository;
    private final List<Calculation<Double>> calculations = new ArrayList<>();

    public TeamService(TeamRepository repository) {
        this.repository = repository;
        calculations.add(new MaxCalc());
        calculations.add(new AverageCalc());
    }

    private List<Double> pointsList() {
        List<Double> list = new ArrayList<>();
        for (Team t : repository.findAll()) {
            list.add((double) pointsOf(t));
        }
        return list;
    }

    private List<Double> goalsScoredList() {
        List<Double> list = new ArrayList<>();
        for (Team t : repository.findAll()) {
            list.add((double) t.getGoalsScored());
        }
        return list;
    }

    private int pointsOf(Team t) {
        return t.getWins() * WIN_POINTS + t.getDraws() * DRAW_POINTS;
    }

    @Override
    public double maxPoints() {
        return calculations.get(0).calculate(pointsList());
    }

    @Override
    public double averageGoalsScored() {
        return calculations.get(1).calculate(goalsScoredList());
    }

    @Override
    public Set<String> uniqueCities() {
        Set<String> cities = new LinkedHashSet<>();
        for (Team t : repository.findAll()) {
            cities.add(t.getCity());
        }
        return cities;
    }

    @Override
    public List<Team> findByGoalsScoredGreaterThan(int threshold) {
        return findByGoalsScoredGreaterThan(repository.findAll(), threshold);
    }

    /**
     * перегрузка: фильтр по произвольному списку команд.
     *
     * @param source исходный список
     * @param threshold порог по забитым голам
     * @return отфильтрованный список
     */
    public List<Team> findByGoalsScoredGreaterThan(List<Team> source, int threshold) {
        List<Team> result = new ArrayList<>();
        for (Team t : source) {
            if (t.getGoalsScored() > threshold) {
                result.add(t);
            }
        }
        return result;
    }

    @Override
    public Map<String, Integer> pointsByCity() {
        Map<String, Integer> points = new HashMap<>();
        for (Team t : repository.findAll()) {
            points.put(t.getCity(), points.getOrDefault(t.getCity(), 0) + pointsOf(t));
        }
        return points;
    }

    /**
     * демонстрация полиморфизма: печатает результаты всех расчётов.
     */
    public void printAllCalculations() {
        List<Double> points = pointsList();
        for (Calculation<Double> calc : calculations) {
            calc.print(points);
        }
    }
}