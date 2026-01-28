package study.kireeva.autotesting;

public class Calculator {
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Невозможно вычислить факториал отрицательного числа");
        if (n == 0 || n == 1) return 1;
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
