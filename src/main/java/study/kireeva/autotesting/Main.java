package study.kireeva.autotesting;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("1) Напечатать в столбец три слова: Orange, Banana, Apple");
        printThreeWords();

        System.out.println("2) Сумма чисел -16 и 250 “Сумма положительная” или “Сумма отрицательная”");
        checkSumSign();

        System.out.println("3) Значение 60, консоль  вывести сообщение “Красный” меньше 0 (0 включительно), если лежит в пределах от 0(0 исключительно) до 100 (100 включительно), то “Желтый”, если больше 100 (100 исключительно) - “Зеленый”");
        printColor();

        System.out.println("4)");
        compareNumbers();

        int int51=5;
        int int52=7;

        System.out.println("5) Лежит ли сумма " + int51 + " и " + int52 + " между 10 и 20?");
        System.out.println(isSumBetween10To20(5, 7));

        int int6=-5;
        System.out.println("6) Число "+int6+ " положительное или отрицательное");
        printSign(-5);

        int int7=-11;
        System.out.println("7) Число отрицательное "+int7+"?");
        System.out.println(isNegative(int7));



        String str8 = "Apple";
        int n8 = 3;
        System.out.println("8) Напечатать строку " + str8 + " " + n8 + " раз");
        printStringNTimes(str8, n8);

        int year9 = 2026;
        System.out.println("9)" + year9 + " год високосным?");
        System.out.println(isLeapYear(year9));

        System.out.println("10)");
        invertBinaryArray();

        System.out.println("11) Заполнить массив из 100 элементов числами от 1 до 100");
        fillArray1To100();

        System.out.println("12)");
        multiplyLessThan6();

        System.out.println("13) Создать квадратную матрицу и заполнить главную и побочную диагональ единицами ([0][0], [1][1], ...)");
        fillDiagonal();

        int len14 = 5;
        int initVal14 = 21;
        System.out.println("14) Создать массив длиной " + len14 + ", заполненный числом " + initVal14);
        System.out.println(Arrays.toString(createArrayFillElementsLen(len14, initVal14)));
    }

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = -16;
        int b = 250;
        if (a + b >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }


    public static void printColor() {
        int value = 60;
        String color = value <= 0 ? "Красный"
                : value <= 100 ? "Желтый"
                : "Зеленый";
        System.out.println(color);
    }

    public static void compareNumbers() {
        int a = 1;
        int b = 42;
        if (a >= b) {
            System.out.println(a+" >= "+b);
        } else {
            System.out.println(a+" < "+b);
        }
    }

    public static boolean isSumBetween10To20(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    public static void printSign(int number) {
        if (number >= 0) {
            System.out.println("Положительное");
        } else {
            System.out.println("Отрицательное");
        }
    }

    public static boolean isNegative(int number) {
        return number < 0;
    }

    public static void printStringNTimes(String str, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(str);
        }
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0) && (year % 100 != 0) || (year % 400 == 0);
    }

    public static void invertBinaryArray() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.print("Начальное значение: ");
        System.out.println(Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] == 0 ? 1 : 0;
        }

        System.out.print("Инвертированное: ");
        System.out.println(Arrays.toString(arr));
    }

    public static void fillArray1To100() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void multiplyLessThan6() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.print("Начальное значение: ");
        System.out.println(Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }

        System.out.print("Все меньше 6 умножены на 2: ");
        System.out.println(Arrays.toString(arr));
    }

    public static void fillDiagonal() {
        int n = 5;
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            matrix[i][i] = 1;
        }
        for (int i = 0; i < n; i++) {
            matrix[n - i - 1][i] = 1;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }


    }

    public static int[] createArrayFillElementsLen(int len, int initialValue) {
        int[] arr = new int[len];
        Arrays.fill(arr, initialValue);
        return arr;
    }

}