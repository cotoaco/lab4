import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("ошибка, введите целое число");
            }
        }
    }
    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().replace(',','.'));
            }
            catch (NumberFormatException e) {
                System.out.println("ошибка, введите число");
            }
        }
    }
    public static long readLong(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Long.parseLong(sc.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("ошибка, введите целое число");
            }
        }
    }
    public static String readString(String message) {
        System.out.print(message);
        return sc.nextLine();
    }
    public static int readPositiveCount(String message) {
        while (true) {
            int n = readInt(message);
            if (n > 0) {
                return n;
            }
            System.out.println("количетство должно быть больше нуля");
        }
    }

    public static void task1() {
        System.out.println("задание 1 задача 1");
        int number = readInt("введите число для коробки ");
        Box<Integer> box = new Box<>();
        try {
            box.put(number);
            System.out.println("коробка " + box);
            System.out.println(("коробка заполнена " + !box.isEmpty()));
            showBox(box);
            Integer result = box.remove();
            System.out.println("извлечённое значение: " + result);
            System.out.println("после извлечения: " + box);
            System.out.println("коробка пуста: " + box.isEmpty());
            box.put(10);
            box.put(20);
        }
        catch (IllegalStateException e) {
            System.out.println("исключение " + e.getMessage());
        }
    }
    public static void showBox(Box<Integer> box) {
        System.out.println("значение из отдельного метода " + box.get());
    }

    public static void task2() {
        System.out.println("задание 1 задача 2");
        Storage<Integer> storage1 = new Storage<Integer>(null);
        Storage<Integer> storage2 = new Storage<Integer>(readInt("Введите целое число для второго хранилища: "));
        Storage<String> storage3 = new Storage<String>(null);
        Storage<String> storage4 = new Storage<String>(readString("Введите строку для четвёртого хранилища: "));
        System.out.println("результаты ");
        showIntegerStorage(storage1, 0);
        showIntegerStorage(storage2, -1);
        showStringStorage(storage3, "default");
        showStringStorage(storage4, "hello world");
    }
    public static void showIntegerStorage(Storage<Integer> storage, Integer alternative) {
        System.out.println(storage + " => " + storage.getOrElse(alternative));
    }
    public static void showStringStorage(Storage<String> storage, String alternative) {
        System.out.println(storage + " => " + storage.getOrElse(alternative));
    }

    public static void task3() {
        System.out.println("задание 2 задача 2");
        int a = readInt("введите целое число(инт) ");
        double b = readDouble("введите дробное число(дабл) ");
        long c = readLong("введите целое число(лонг) ");
        Box<Integer> box1 = new Box<>(a);
        Box<Double> box2 = new Box<>(b);
        Box<Long> box3 = new Box<>(c);
        System.out.println("созданные коробки ");
        System.out.println(box1);
        System.out.println(box2);
        System.out.println(box3);
        double max = GenericMethods.findMax(box1, box2, box3);
        System.out.println("максимальное значение " + max);
    }
    public static List<int[]> readArrays() {
        int count = readPositiveCount("количество массивов ");
        List<int[]> arrays = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            System.out.println("массив № " + (i + 1));
            int size = readPositiveCount("количество элементов: ");
            int[] array = new int[size];
            for(int j = 0; j < size; j++) {
                array[j] = readInt("введите элемент " + (j + 1));
            }
            arrays.add(array);
        }
        return arrays;
    }

    public static void task4() {
        System.out.println("задание 3 задача 1");
        System.out.println("\n1. определение длины строк");
        List<String> words = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            words.add(readString("введите строку №" + (i + 1)));
        }
        List<Integer> lengths = GenericMethods.map(words, String::length);
        System.out.println("исходные строки: " + words);
        System.out.println("длины строк: " + lengths);
        System.out.println("\n2. преобразование чисел");
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            numbers.add(readInt("введите число №" + (i + 1)));
        }
        List<Integer> absoluteNumbers = GenericMethods.map(numbers, n -> n < 0 ? -n : n);
        System.out.println("исходные числа: " + numbers);
        System.out.println("результат: " + absoluteNumbers);
        System.out.println("\n3. поиск максимума в массивах");
        List<int[]> arrays = readArrays();
        List<Integer> maxima = GenericMethods.map(arrays,arr -> Arrays.stream(arr).max().orElse(0));
        System.out.println("максимальные элементы: " + maxima);
    }

    public static void task5() {
        System.out.println("задание 3 задача 2");
        System.out.println("\n1. фильтрация строк");
        int count = readPositiveCount("количество строк ");
        List<String> words = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            words.add(readString("введите строку: "));
        }
        List<String> filteredWords = GenericMethods.filter(words, word -> word.length() >= 3);
        System.out.println("исходные строки: " + words);
        System.out.println("результат: " + filteredWords);
        System.out.println("\n2. фильтрация чисел");
        count = readPositiveCount("количество чисел ");
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            numbers.add(readInt("введите число: "));
        }
        List<Integer> filteredNumbers = GenericMethods.filter(numbers, n -> n <= 0);
        System.out.println("исходные числа: " + numbers);
        System.out.println("неположительные числа: " + filteredNumbers);
        System.out.println("\n3. фильтрация массивов");
        List<int[]> arrays = readArrays();
        List<int[]> filteredArrays = GenericMethods.filter(arrays, arr -> Arrays.stream(arr).noneMatch(n -> n > 0));
        System.out.println("массивы без положительных элементов:");
        for (int[] arr : filteredArrays) {
            System.out.println(Arrays.toString(arr));
        }
    }

    public static void task6() {
        System.out.println("задание 3 задача 3");
        System.out.println("\n1. объединение строк");
        int count = readPositiveCount("количество строк: ");
        List<String> words = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            words.add(readString("введите строку: "));
        }
        String combined = GenericMethods.reduce(words, "", String::concat);
        System.out.println("результат: " + combined);
        System.out.println("\n2. сумма чисел");
        count = readPositiveCount("количество чисел: ");
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            numbers.add(readInt("введите число: "));
        }
        Integer sum = GenericMethods.reduce(numbers, 0, Integer::sum);
        System.out.println("сумма: " + sum);
        System.out.println("\n3. подсчёт элементов вложенных списков");
        int listCount = readPositiveCount("количество списков ");
        List<List<Integer>> nestedLists = new ArrayList<>();
        for (int i = 0; i < listCount; i++) {
            System.out.println("список №" + (i + 1));
            int size = readPositiveCount("количество элементов ");
            List<Integer> inner = new ArrayList<>();
            for (int j = 0; j < size; j++) {
                inner.add(readInt("введите число: "));
            }
            nestedLists.add(inner);
        }
        List<Integer> sizes = GenericMethods.map(nestedLists, List::size);
        Integer total = GenericMethods.reduce(sizes, 0, Integer::sum);
        System.out.println("вложенные списки " + nestedLists);
        System.out.println("количество элементов " + total);
        List<Integer> emptyList = new ArrayList<>();
        Integer emptyResult = GenericMethods.reduce(emptyList, 0, Integer::sum);
        System.out.println("результат для пустого списка " + emptyResult);
    }

    public static void task7() {
        System.out.println("задание 3 задача 4");
        System.out.println("\n1. группировка чисел");
        int count = readPositiveCount("количество чисел ");
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            numbers.add(readInt("введите число: "));
        }
        Map<String, List<Integer>> groupedNumbers =
                GenericMethods.collect(
                        numbers,
                        HashMap::new,
                        (map, n) -> map.computeIfAbsent(
                                n > 0 ? "Положительные" :
                                        n < 0 ? "Отрицательные" : "Нулевые",
                                key -> new ArrayList<>()
                        ).add(n)
                );
        System.out.println("результат: " + groupedNumbers);
        System.out.println("\n2. группировка строк по длине");
        count = readPositiveCount("количество строк: ");
        List<String> words = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            words.add(readString("введите строку: "));
        }
        Map<Integer, List<String>> groupedWords =
                GenericMethods.collect(
                        words,
                        TreeMap::new,
                        (map, word) -> map.computeIfAbsent(
                                word.length(),
                                key -> new ArrayList<>()
                        ).add(word)
                );
        System.out.println("результат: " + groupedWords);
        System.out.println("\n3. удаление повторяющихся строк");
        count = readPositiveCount("количество строк ");
        List<String> duplicateWords = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            duplicateWords.add(readString("введите строку "));
        }
        Set<String> uniqueWords = GenericMethods.collect(
                duplicateWords,
                LinkedHashSet::new,
                Set::add
        );
        System.out.println("исходные строки " + duplicateWords);
        System.out.println("множество без повторений " + uniqueWords);
    }

    public static void main(String[] args) {
        GenericMethods methods = new GenericMethods();
        System.out.println(methods);
        while (true) {

            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("1. Обобщённая коробка");
            System.out.println("2. Неизменяемое хранилище");
            System.out.println("3. Поиск максимума");
            System.out.println("4. Функция");
            System.out.println("5. Фильтр");
            System.out.println("6. Сокращение");
            System.out.println("7. Коллекционирование");
            System.out.println("0. Выход");

            int choice = readInt("Выберите задание: ");
            switch (choice) {
                case 1:
                    task1();
                    break;

                case 2:
                    task2();
                    break;

                case 3:
                    task3();
                    break;

                case 4:
                    task4();
                    break;

                case 5:
                    task5();
                    break;

                case 6:
                    task6();
                    break;

                case 7:
                    task7();
                    break;

                case 0:
                    System.out.println("Программа завершена.");
                    sc.close();
                    return;

                default:
                    System.out.println(
                            "Ошибка! Такого пункта меню нет."
                    );
            }
        }
    }
}