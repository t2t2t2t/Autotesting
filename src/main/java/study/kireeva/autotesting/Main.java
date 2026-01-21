package study.kireeva.autotesting;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        try {
            String[][] validArray = {
                    {"1", "2", "3", "4"},
                    {"5", "6", "7", "8"},
                    {"9", "10", "11", "12"},
                    {"13", "14", "15", "16"}
            };
            printArray(validArray);
            System.out.println("Сумма элементов: " + sumArray(validArray));
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }

        System.out.println("═".repeat(30));

        try {
            String[][] invalidSizeArray = {
                    {"1", "2", "3"},
                    {"4", "5", "6"},
                    {"7", "8", "9"}
            };
            printArray(invalidSizeArray);
            System.out.println("Сумма элементов: " + sumArray(invalidSizeArray));
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }
        System.out.println("═".repeat(30));

        try {
            String[][] invalidSizeArray = {
                    {"1", "2", "3"},
                    {"4", "5", "6"},
                    {"7", "8", "9"},
                    {"10", "11", "12"}
            };
            printArray(invalidSizeArray);
            System.out.println("Сумма элементов: " + sumArray(invalidSizeArray));
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }
        System.out.println("═".repeat(30));

        try {
            String[][] invalidDataArray = {
                    {"1", "2", "3", "4"},
                    {"5", "abc", "7", "8"},
                    {"9", "10", "11", "12"},
                    {"13", "14", "15", "16"}
            };
            printArray(invalidDataArray);
            System.out.println("Сумма элементов: " + sumArray(invalidDataArray));
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());

        }
        System.out.println("═".repeat(30));

        try {
            int[] arr = {1, 2, 3};
            Arrays.stream(arr).forEach(i -> System.out.print(i + " "));
            System.out.println("Возьмем 5 элемент");
            System.out.println(arr[5]);
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + e.getMessage());
        }

    }

    public static int sumArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
        if (array == null || array.length != 4) {
            throw new MyArraySizeException("Массив должен иметь 4 строки");
        }
        for (int i = 0; i < 4; i++) {
            if (array[i] == null || array[i].length != 4) {
                throw new MyArraySizeException("Каждая строка должна содержать 4 элемента. Ошибка в строке " + (i + 1));
            }
        }

        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("Неверные данные в ячейке [" + i + "][" + j + "]: \"" + array[i][j] + "\"");
                }
            }
        }
        return sum;
    }

    public static void printArray(String[][] array) {
        System.out.println("Массив :");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}