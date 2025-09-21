package lesson_2;

import java.util.Arrays;
import java.util.Random;

public class Lesson_2 {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println("Метод 1:");
        printThreeWords();
        System.out.println();

        System.out.println("Метод 2:");
        checkSumSign();
        System.out.println();

        System.out.println("Метод 3:");
        printColor();
        System.out.println();

        System.out.println("Метод 4:");
        compareNumbers();
        System.out.println();

        System.out.println("Метод 5:");
        System.out.println(isSumInRange10To20(random.nextInt(), random.nextInt()));
        System.out.println();

        System.out.println("Метод 6:");
        printNumberSign(random.nextInt());
        System.out.println();

        System.out.println("Метод 7:");
        System.out.println(isNegative(random.nextInt()));
        System.out.println();

        System.out.println("Метод 8:");
        repeatPrint("Проверка метода", 5);
        System.out.println();

        System.out.println("Метод 9:");
        System.out.println(isLeapYear(random.nextInt()));
        System.out.println();

        System.out.println("Метод 10:");
        invertBinaryArray();
        System.out.println();

        System.out.println("Метод 11:");
        fillArrayWith1To100();
        System.out.println();

        System.out.println("Метод 12:");
        doubleIfLessThanSix();
        System.out.println();

        System.out.println("Метод 13:");
        createDiagonalMatrix();
        System.out.println();

        System.out.println("Метод 14:");
        System.out.println(Arrays.toString(initializeArray(random.nextInt(20), random.nextInt(100))));
    }

    private static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    private static void checkSumSign() {
        Random random = new Random();
        int a = random.nextInt();
        int b = random.nextInt();
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    private static void printColor() {
        Random random = new Random();
        int value = random.nextInt();
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else if (value > 100) {
            System.out.println("Зеленый");
        }
    }

    private static void compareNumbers() {
        Random random = new Random();
        int a = random.nextInt();
        int b = random.nextInt();
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    private static boolean isSumInRange10To20(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    private static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    private static boolean isNegative(int number) {
        return number < 0;
    }

    private static void repeatPrint(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static void invertBinaryArray() {
        Random random = new Random();
        int[] array = new int[10];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(2);
        }
        System.out.println("Начальный массив:");
        System.out.println(Arrays.toString(array));

        for (int j = 0; j < array.length; j++) {
            if (array[j] == 0) {
                array[j] = 1;
            } else if (array[j] == 1) {
                array[j] = 0;
            }
        }
        System.out.println("Перевернутый массив:");
        System.out.println(Arrays.toString(array));
    }

    private static void fillArrayWith1To100() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        System.out.println(Arrays.toString(array));
    }

    private static void doubleIfLessThanSix() {
        int[] array = new int[]{1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] = array[i] * 2;
            }
        }
        System.out.println(Arrays.toString(array));
    }

    private static void createDiagonalMatrix() {
        int[][] matrix = new int[9][9];
        for (int i = 0; i < 9; i++) {
            matrix[i][i] = 1;
            matrix[i][9 - i - 1] = 1;
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "  ");
            }
            System.out.println();
        }
    }

    private static int[] initializeArray(int len, int initialValue) {
        int[] array = new int[len];
        Arrays.fill(array, initialValue);
        return array;
    }
}
