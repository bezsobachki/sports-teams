package ru.netology.bazhenova.calculation;

import java.util.List;

/**
 * расчёт среднего значения.
 */
public class AverageCalc extends Calculation<Double> {

    public AverageCalc() {
        super("Среднее голов");
    }

    @Override
    public double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        int count = 0;
        for (Double v : data) {
            if (v != null) {
                sum += v;
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }
}