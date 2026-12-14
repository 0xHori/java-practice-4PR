package ru.edu.pr01;

public class SelfCheck {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        check("Базовая стоимость", OrderCalculator.calculateBase(2, 100) == 200);
        check("НДС после скидки", near(OrderCalculator.calculateTotal(2, 100, 10, 20), 216));
        check("Вариант 1, НДС 10%", near(OrderCalculator.calculateTotal(2, 100, 10,
                OrderCalculator.DEFAULT_VAT_RATE), 198));
        check("Типовой пример", near(OrderCalculator.calculateTotal(12, 2490.50, 5, 10), 31230.87));
        check("Нижняя граница количества", OrderCalculator.isValid(1, 0.01, 0));
        check("Верхняя граница количества и цены", OrderCalculator.isValid(10000, 5000000, 30));
        check("Положительная цена меньше копейки", OrderCalculator.isValid(1, 0.001, 0));
        check("Нулевое количество", !OrderCalculator.isValid(0, 100, 0));
        check("Количество выше лимита", !OrderCalculator.isValid(10001, 100, 0));
        check("Нулевая цена", !OrderCalculator.isValid(1, 0, 0));
        check("Отрицательная цена", !OrderCalculator.isValid(1, -1, 0));
        check("Цена выше лимита", !OrderCalculator.isValid(1, 5000000.01, 0));
        check("Отрицательная скидка", !OrderCalculator.isValid(1, 100, -0.01));
        check("Скидка выше лимита", !OrderCalculator.isValid(1, 100, 30.01));
        check("Цена NaN", !OrderCalculator.isValid(1, Double.NaN, 0));
        check("Скидка NaN", !OrderCalculator.isValid(1, 100, Double.NaN));
        check("Цена Infinity", !OrderCalculator.isValid(1, Double.POSITIVE_INFINITY, 0));
        check("Скидка Infinity", !OrderCalculator.isValid(1, 100, Double.POSITIVE_INFINITY));
        checkThrows("Невалидный заказ", () -> OrderCalculator.calculateTotal(0, 100, 0, 10));
        checkThrows("НДС NaN", () -> OrderCalculator.calculateTotal(1, 100, 0, Double.NaN));
        checkThrows("НДС отрицательный", () -> OrderCalculator.calculateTotal(1, 100, 0, -1));
        checkThrows("НДС Infinity", () -> OrderCalculator.calculateTotal(1, 100, 0, Double.POSITIVE_INFINITY));
        check("Максимальная сумма", near(OrderCalculator.calculateTotal(10000, 5000000, 30, 10),
                38500000000.0));
        System.out.printf("Итого: PASS = %d, FAIL = %d%n", passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static boolean near(double actual, double expected) {
        return Math.abs(actual - expected) < 0.000001;
    }

    private static void checkThrows(String name, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (IllegalArgumentException expected) {
            check(name, true);
        }
    }

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
    }
}
