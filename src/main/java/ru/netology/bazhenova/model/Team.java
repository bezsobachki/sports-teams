package ru.netology.bazhenova.model;

/**
 * модель спортивной команды. Поля соответствуют колонкам CSV-файла.
 */
public class Team {
    private static final String TO_STRING_TEMPLATE =
            "Team{id='%s', name='%s', city='%s', matches=%d, wins=%d, draws=%d, losses=%d, goalsScored=%d, goalsConceded=%d}";

    private String id;
    private String name;
    private String city;
    private int matches;
    private int wins;
    private int draws;
    private int losses;
    private int goalsScored;
    private int goalsConceded;

    public Team() {
    }

    public Team(String id, String name, String city,
                int matches, int wins, int draws, int losses,
                int goalsScored, int goalsConceded) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.matches = matches;
        this.wins = wins;
        this.draws = draws;
        this.losses = losses;
        this.goalsScored = goalsScored;
        this.goalsConceded = goalsConceded;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getMatches() { return matches; }
    public void setMatches(int matches) { this.matches = matches; }

    public int getWins() { return wins; }
    public void setWins(int wins) { this.wins = wins; }

    public int getDraws() { return draws; }
    public void setDraws(int draws) { this.draws = draws; }

    public int getLosses() { return losses; }
    public void setLosses(int losses) { this.losses = losses; }

    public int getGoalsScored() { return goalsScored; }
    public void setGoalsScored(int goalsScored) { this.goalsScored = goalsScored; }

    public int getGoalsConceded() { return goalsConceded; }
    public void setGoalsConceded(int goalsConceded) { this.goalsConceded = goalsConceded; }

    @Override
    public String toString() {
        return String.format(TO_STRING_TEMPLATE,
                id, name, city, matches, wins, draws, losses, goalsScored, goalsConceded);
    }
}