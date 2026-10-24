import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main app = new Main();
        app.start();
    }
    void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. 1.3 - Имена (базовые)");
            System.out.println("2. 2.2 - Человек с именем");
            System.out.println("3. 2.3 - Человек с родителем");
            System.out.println("4. 3.3 - Города и пути (граф)");
            System.out.println("5. 4.5 - Создаём имена (перегрузка)");
            System.out.println("6. 4.6 - Создаём человека (делегирование)");
            System.out.println("7. 5.2 - Кот мяукает");
            System.out.println("0. Выход");
            int a = readInt(sc, "Выберите пункт меню (0-7): ", 0, 7);
            if (a == 0) {
                System.out.println("Программа завершена");
                break;
            }
            switch (a) {
                case 1:
                    Task1_3(sc);
                    break;
                case 2:
                    Task2_2(sc);
                    break;
                case 3:
                    Task2_3(sc);
                    break;
                case 4:
                    Task3_3(sc);
                    break;
                case 5:
                    Task4_5(sc);
                    break;
                case 6:
                    Task4_6(sc);
                    break;
                case 7:
                    Task5_2(sc);
                    break;
            }
        }
        sc.close();
    }
    void Task1_3(Scanner sc) {
        String name = readNES(sc, "Введите личное имя (обязательно): ");
        String fam = readOS(sc, "Введите фамилию (Enter, если нет): ");
        String otch = readOS(sc, "Введите отчество (Enter, если нет): ");
        Name n;
        if (fam != null && otch != null) {
            n = new Name(fam, name, otch);
        } else if (fam != null) {
            n = new Name(fam, name);
        } else {
            n = new Name(name);
        }
        System.out.println("Созданный объект: " + n);
    }
    void Task2_2(Scanner sc) {
        String nameStr = readNES(sc, "Введите личное имя человека: ");
        String famStr = readOS(sc, "Введите фамилию (Enter, если нет): ");
        int height = readInt(sc, "Введите рост человека (в см, от 50 до 250): ", 50, 250);
        Name personName;
        if (famStr != null) {
            personName = new Name(famStr, nameStr);
        } else {
            personName = new Name(nameStr);
        }
        Person p = new Person(personName, height);
        System.out.println("Созданный человек: " + p);
    }
    void Task2_3(Scanner sc) {
        System.out.println("Шаг 1: Отец");
        String dadFam = readNES(sc, "Введите фамилию отца: ");
        String dadName = readNES(sc, "Введите имя отца: ");
        int dadHeight = readInt(sc, "Введите рост отца (50-250): ", 50, 250);
        PersonWithDad dad = new PersonWithDad(new Name(dadFam, dadName), dadHeight);
        System.out.println("Отец: " + dad);
        System.out.println("Шаг 2: Ребёнок");
        String childName = readNES(sc, "Введите имя ребёнка: ");
        String childFam = readOS(sc, "Введите фамилию (Enter, чтобы взять от отца): ");
        String childOtch = readOS(sc, "Введите отчество (Enter, чтобы сформировать от имени отца): ");
        int childHeight = readInt(sc, "Введите рост ребёнка (50-250): ", 50, 250);
        Name childNameObj = new Name(childFam, childName, childOtch);
        PersonWithDad child = new PersonWithDad(childNameObj, childHeight, dad);
        System.out.println("Ребёнок: " + child);
    }
    void Task3_3(Scanner sc) {
        int count = readInt(sc, "Сколько городов создать? (от 2 до 10): ", 2, 10);
        City[] cities = new City[count];
        for (int i = 0; i < count; i++) {
            String cName = readNES(sc, "Название города #" + (i + 1) + ": ");
            cities[i] = new City(cName);
        }
        int pathsCount = readInt(sc, "Сколько путей добавить?: ", 0, count * (count - 1));
        for (int i = 0; i < pathsCount; i++) {
            System.out.println("Список доступных городов:");
            for (int j = 0; j < count; j++) {
                System.out.println((j + 1) + ". " + cities[j].name);
            }
            int from = readInt(sc, "Город отправления (1-" + count + "): ", 1, count) - 1;
            int to = readInt(sc, "Город назначения (1-" + count + "): ", 1, count) - 1;
            int cost = readInt(sc, "Стоимость пути: ", 1, 100000);
            cities[from].AddPuti(cities[to], cost);
        }
        System.out.println("Итоговые города и пути:");
        for (int i = 0; i < count; i++) {
            System.out.println(cities[i]);
        }
    }
    void Task4_5(Scanner sc) {
        System.out.println("1. Только имя");
        System.out.println("2. Имя и фамилия");
        System.out.println("3. Имя, фамилия и отчество");
        int v = readInt(sc, "Выберите вариант конструктора (1-3): ", 1, 3);
        String name = readNES(sc, "Введите имя: ");
        Name4_5 res;
        if (v == 1) {
            res = new Name4_5(name);
        } else if (v == 2) {
            String fam = readNES(sc, "Введите фамилию: ");
            res = new Name4_5(name, fam);
        } else {
            String fam = readNES(sc, "Введите фамилию: ");
            String otch = readNES(sc, "Введите отчество: ");
            res = new Name4_5(name, fam, otch);
        }
        System.out.println("Создано: " + res);
    }
    void Task4_6(Scanner sc) {
        System.out.println("1. Создать человека без отца");
        System.out.println("2. Создать человека с отцом");
        int v = readInt(sc, "Выберите вариант (1-2): ", 1, 2);
        if (v == 1) {
            String name = readNES(sc, "Введите имя: ");
            int height = readInt(sc, "Введите рост (50-250): ", 50, 250);
            PersonWithDad4_6 p = new PersonWithDad4_6(name, height);
            System.out.println("Создан: " + p);
        } else {
            String dadName = readNES(sc, "Введите имя отца: ");
            String dadFam = readNES(sc, "Введите фамилию отца: ");
            int dadHeight = readInt(sc, "Введите рост отца (50-250): ", 50, 250);
            PersonWithDad4_6 dad = new PersonWithDad4_6(new Name4_5(dadName, dadFam), dadHeight);
            String childName = readNES(sc, "Введите имя ребёнка: ");
            int childHeight = readInt(sc, "Введите рост ребёнка (50-250): ", 50, 250);
            PersonWithDad4_6 child = new PersonWithDad4_6(childName, childHeight, dad);
            System.out.println("Отец: " + dad);
            System.out.println("Ребёнок: " + child);
        }
    }
    void Task5_2(Scanner sc) {
        String name = readNES(sc, "Введите имя кота: ");
        Cat cat = new Cat(name);
        System.out.println("Создан: " + cat);
        System.out.println("1. Мяукнуть один раз (meow())");
        System.out.println("2. Мяукнуть N раз (meow(n))");
        int choice = readInt(sc, "Выберите действие (1-2): ", 1, 2);
        if (choice == 1) {
            cat.meow();
        } else {
            int n = readInt(sc, "Сколько раз мяукнуть? (1-20): ", 1, 20);
            cat.meow(n);
        }
    }
    int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int val = Integer.parseInt(line);
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.println("Ошибка: число должно быть от " + min + " до " + max);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }
    String readNES(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Ошибка: строка не может быть пустой");
        }
    }
    String readOS(Scanner sc, String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            return null;
        } else {
            return line;
        }
    }
}