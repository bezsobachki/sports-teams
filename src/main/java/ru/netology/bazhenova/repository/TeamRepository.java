package ru.netology.bazhenova.repository;

import ru.netology.bazhenova.model.Team;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * хранит записи Team в памяти (Map: id -> Team) и реализует CRUD.
 */
public class TeamRepository {
    private final Map<String, Team> storage = new HashMap<>();

    /**
     * создаёт запись. Если ключ уже существует — бросает исключение.
     *
     * @param team команда для сохранения
     * @throws IllegalArgumentException если id уже занят
     */
    public void create(Team team) {
        if (storage.containsKey(team.getId())) {
            throw new IllegalArgumentException("Команда с id=" + team.getId() + " уже существует");
        }
        storage.put(team.getId(), team);
    }

    /**
     * возвращает команду по id.
     *
     * @param id идентификатор
     * @return команда или null
     */
    public Team findById(String id) {
        return storage.get(id);
    }

    /**
     * обновляет запись по id.
     *
     * @param team обновлённая команда
     */
    public void update(Team team) {
        storage.put(team.getId(), team);
    }

    /**
     * удаляет запись по id.
     *
     * @param id идентификатор
     */
    public void delete(String id) {
        storage.remove(id);
    }

    /**
     * возвращает все команды.
     *
     * @return список команд
     */
    public List<Team> findAll() {
        return new ArrayList<>(storage.values());
    }
}