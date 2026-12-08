package ru.netology.bazhenova.calculation;

import java.util.List;

/**
 * абстрактный обобщённый класс расчёта по списку чисел.
 *
 * @param <T> тип чисел
 */
public abstract class Calculation<T extends Number> {
    private final String name;

    public Calculation(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * выполняет расчёт по переданным данным.
     *
     * @param data список чисел
     * @return результат расчёта
     */
    public abstract double calculate(List<T> data);

    /**
     * печатает имя расчёта и результат в формате «имя : значение».
     *
     * @param data список чисел
     */
    public void print(List<T> data) {
        System.out.printf("%-25s : %.2f%n", name, calculate(data));
    }
}