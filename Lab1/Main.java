import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private int intCheck(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("Ошибка! Введите целое число");
            scanner.next();
            System.out.print(message);
        }
        return scanner.nextInt();
    }
    private double DoubleCheck(String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            System.out.println("Ошибка! Введите вещественное число");
            scanner.next();
            System.out.print(message);
        }
        return scanner.nextDouble();
    }
    private char CharCheck(String message) {
        System.out.print(message);
        String input = scanner.next();
        while (input.length() != 1) {
            System.out.println("Ошибка! Введите один символ");
            System.out.print(message);
            input = scanner.next();
        }
        return input.charAt(0);
    }
    private long LongCheck(String message) {
        System.out.print(message);
        while (!scanner.hasNextLong()) {
            System.out.println("Ошибка! Введите целое число");
            scanner.next();
            System.out.print(message);
        }
        return scanner.nextLong();
    }
    private int[] ArrayCheck() {
        int size = intCheck("Введите размер массива: ");
        while (size <= 0) {
            System.out.println("Размер массива должен быть больше 0");
            size = intCheck("Введите размер массива");
        }
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = intCheck("Введите элемент [" + i + "]: ");
        }
        return arr;
    }
    public double fraction(double x) {
        return x - (int) x;
    }
    public int charToNum(char x) {
        return x - '0';
    }
    public boolean is2Digits(int x) {
        return (x>= 10 && x <= 99) || (x >= -99 && x <= -10);
    }
    public boolean isInRange(int a, int b, int num) {
        return (num >= a && num <= b) || (num >= b && num <= a);
    }
    public boolean isEqual(int a, int b, int c) {
        return a == b && b == c;
    }
    public int abs(int x) {
        if (x < 0) {
            return -x;
        }
        return x;
    }
    public boolean is35(int x) {
        if (x % 3 == 0 && x % 5 == 0) {
            return false;
        }
        return x % 3 == 0 || x % 5 == 0;
    }
    public int max3(int x, int y, int z) {
        int max = x;
        if (y > max) {
            max = y;
        }
        if (z > max) {
            max = z;
        }
        return max;
    }
    public int sum2 (int x, int y) {
        int summ = x + y;
        if (summ >= 10 && summ <= 19) {
            return 20;
        }
        return summ;
    }
    public String day(int x) {
        return switch (x) {
            case 1 -> "понедельник";
            case 2 -> "вторник";
            case 3 -> "среда";
            case 4 -> "четверг";
            case 5 -> "пятница";
            case 6 -> "суббота";
            case 7 -> "воскресенье";
            default -> "это не день недели";
        };
    }
    public String listNums(int x) {
        String res = "";
        for (int i = 0; i <= x ; i++) {
            res += i + " ";
        }
        return res;
    }
    public String chet(int x) {
        String res = "";
        for (int i = 0; i <= x; i += 2) {
            res += i + " ";
        }
        return res;
    }
    public int numLen(long x) {
        int cnt = 0;
        while (x != 0) {
            x = x / 10;
            cnt++;
        }
        return -1;
    }
    public void square(int x) {
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < x; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void rightTriangle(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = 0; j < x - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public int findFirst(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }
    public int maxAbs(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (Math.abs(arr[i]) > Math.abs(max)) {
                max = arr[i];
            }
        }
        return max;
    }
    public int[] add(int[] arr, int[] ins, int pos) {
        int[] res = new int[arr.length + ins.length];
        for (int i = 0; i < pos; i++) {
            res[i] = arr[i];
        }
        for (int i = 0; i < ins.length; i++) {
            res[pos + i] = ins[i];
        }
        for (int i = pos; i < arr.length; i++) {
            res[i + ins.length] = arr[i];
        }
        return res;
    }
    public int[] reverseBack(int[] arr) {
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            res[arr.length - 1 - i] = arr[i];
        }
        return res;
    }
    public int[] findAll(int[] arr, int x) {
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                cnt++;
            }
        }
        int[] res = new int[cnt];
        int j =0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                res[j] = i;
                j++;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Main program = new Main();
        while (true) {
            System.out.println("1 - Задание 1. Методы");
            System.out.println("2 - Задание 2. Условия");
            System.out.println("3 - Задание 3. Циклы");
            System.out.println("4 - Задание 4. Массивы");
            System.out.println("0 - Выход");
            int block = program.intCheck("Выберите блок: ");
            if (block == 0) {
                System.out.println("Программа завершена.");
                break;
            }
            switch (block) {
                case 1: {
                    System.out.println("1 - Дробная часть");
                    System.out.println("3 - Букву в число");
                    System.out.println("5 - Двузначное");
                    System.out.println("7 - Диапазон");
                    System.out.println("9 - Равенство");
                    int task = program.intCheck("Выберите задачу: ");
                    switch (task) {
                        case 1: {
                            double x = program.DoubleCheck("Введите вещественное число: ");
                            System.out.println("Результат: " + program.fraction(x));
                            break;
                        }
                        case 3: {
                            char x = program.CharCheck("Введите цифру: ");
                            System.out.println("Результат: " + program.charToNum(x));
                            break;
                        }
                        case 5: {
                            int x = program.intCheck("Введите целое число: ");
                            System.out.println("Результат: " + program.is2Digits(x));
                            break;
                        }
                        case 7: {
                            int a = program.intCheck("Введите первую границу: ");
                            int b = program.intCheck("Введите вторую границу: ");
                            int num = program.intCheck("Введите число: ");
                            System.out.println("Результат: " + program.isInRange(a, b, num));
                            break;
                        }
                        case 9: {
                            int a = program.intCheck("Введите a: ");
                            int b = program.intCheck("Введите b: ");
                            int c = program.intCheck("Введите c: ");
                            System.out.println("Результат: " + program.isEqual(a, b, c));
                            break;
                        }
                        default:
                            System.out.println("Такой задачи нет.");
                    }
                    break;
                }
                case 2: {
                    System.out.println("1 - Модуль числа");
                    System.out.println("3 - Тридцать пять");
                    System.out.println("5 - Тройной максимум");
                    System.out.println("7 - Двойная сумма");
                    System.out.println("9 - День недели");
                    int task = program.intCheck("Выберите задачу: ");
                    switch (task) {
                        case 1: {
                            int x = program.intCheck("Введите число: ");
                            System.out.println("Результат: " + program.abs(x));
                            break;
                        }
                        case 3: {
                            int x = program.intCheck("Введите число: ");
                            System.out.println("Результат: " + program.is35(x));
                            break;
                        }
                        case 5: {
                            int x = program.intCheck("Введите x: ");
                            int y = program.intCheck("Введите y: ");
                            int z = program.intCheck("Введите z: ");
                            System.out.println("Максимум: " + program.max3(x, y, z));
                            break;
                        }
                        case 7: {
                            int x = program.intCheck("Введите x: ");
                            int y = program.intCheck("Введите y: ");
                            System.out.println("Результат: " + program.sum2(x, y));
                            break;
                        }
                        case 9: {
                            int x = program.intCheck("Введите номер дня недели: ");
                            System.out.println("Результат: " + program.day(x));
                            break;
                        }
                        default:
                            System.out.println("Такой задачи нет.");
                    }
                    break;
                }
                case 3: {
                    System.out.println("1 - Числа подряд");
                    System.out.println("3 - Четные числа");
                    System.out.println("5 - Длина числа");
                    System.out.println("7 - Квадрат");
                    System.out.println("9 - Правый треугольник");
                    int task = program.intCheck("Выберите задачу: ");
                    switch (task) {
                        case 1: {
                            int x = program.intCheck("Введите число: ");
                            System.out.println("Результат: " + program.listNums(x));
                            break;
                        }
                        case 3: {
                            int x = program.intCheck("Введите число: ");
                            System.out.println("Результат: " + program.chet(x));
                            break;
                        }
                        case 5: {
                            long x = program.LongCheck("Введите число: ");
                            System.out.println("Количество знаков: " + program.numLen(x));
                            break;
                        }
                        case 7: {
                            int x = program.intCheck("Введите размер квадрата: ");
                            program.square(x);
                            break;
                        }
                        case 9: {
                            int x = program.intCheck("Введите высоту треугольника: ");
                            program.rightTriangle(x);
                            break;
                        }
                        default:
                            System.out.println("Такой задачи нет.");
                    }
                    break;
                }
                case 4: {
                    System.out.println("1 - Поиск первого значения");
                    System.out.println("3 - Поиск максимального по модулю");
                    System.out.println("5 - Добавление массива в массив");
                    System.out.println("7 - Возвратный реверс");
                    System.out.println("9 - Все вхождения");
                    int task = program.intCheck("Выберите задачу: ");
                    switch (task) {
                        case 1: {
                            int[] arr = program.ArrayCheck();
                            int x = program.intCheck("Какое число найти: ");

                            System.out.println(
                                    "Индекс: " + program.findFirst(arr, x));
                            break;
                        }
                        case 3: {
                            int[] arr = program.ArrayCheck();
                            System.out.println("Результат: " + program.maxAbs(arr));
                            break;
                        }
                        case 5: {
                            System.out.println("Введите исходный массив:");
                            int[] arr = program.ArrayCheck();
                            System.out.println("Введите вставляемый массив:");
                            int[] ins = program.ArrayCheck();
                            int pos = program.intCheck("Введите позицию вставки: ");
                            while (pos < 0 || pos > arr.length) {
                                System.out.println("Некорректная позиция.");
                                pos = program.intCheck("Введите позицию вставки: ");
                            }
                            int[] result = program.add(arr, ins, pos);
                            System.out.println("Результат: " + Arrays.toString(result));
                            break;
                        }
                        case 7: {
                            int[] arr = program.ArrayCheck();
                            int[] result = program.reverseBack(arr);
                            System.out.println("Результат: " + Arrays.toString(result));
                            break;
                        }
                        case 9: {
                            int[] arr = program.ArrayCheck();
                            int x = program.intCheck("Какое число найти: ");
                            int[] result = program.findAll(arr, x);
                            System.out.println("Индексы: " + Arrays.toString(result));
                            break;
                        }
                        default:
                            System.out.println("Такой задачи нет.");
                    }
                    break;
                }
                default:
                    System.out.println("Такого блока нет.");
            }
        }
    }
}