package ru.netology.bazhenova.calculation;

import java.util.List;

/**
 * расчёт максимального значения.
 */
public class MaxCalc extends Calculation<Double> {

    public MaxCalc() {
        super("Максимум очков");
    }

    @Override
    public double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        double max = Double.NEGATIVE_INFINITY;
        for (Double v : data) {
            if (v != null && v > max) {
                max = v;
            }
        }
        return max == Double.NEGATIVE_INFINITY ? 0.0 : max;
    }
}