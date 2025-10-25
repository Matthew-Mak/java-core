package lessons.lesson12.task_streamapi;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Main {

    // 1
    public static void task1() {
        System.out.println("List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);\n");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 2
    public static void task2() {
        System.out.println("List<String> words = List.of(\"apple\", \"banana\", \"pear\", \"pineapple\"); Длиннее 5-ти\n ");
        List<String> words = List.of("apple", "banana", "pear", "pineapple");

        long count = words.stream()
                .filter(w -> w.length() > 5)
                .count();

        System.out.println("Количество: " + count);
        System.out.println();
    }

    // 3
    public static void task3() {
        System.out.println("List<Integer> nums = List.of(10, 2, 33, 4, 25); Максимальное число\n");
        List<Integer> nums = List.of(10, 2, 33, 4, 25);

        OptionalInt max = nums.stream()
                .mapToInt(Integer::intValue)
                .max();

        OptionalInt min = nums.stream()
                .mapToInt(Integer::intValue)
                .min();

        System.out.println("Max = " + max.getAsInt() + ", Min = " + min.getAsInt());
        System.out.println();
    }

    // 4
    public static void task4() {
        System.out.println("List<String> names = List.of(\"Alice\", \"Bob\", \"Charlie\", \"David\"); Средняя длина\n");
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        double average = names.stream()
                .mapToInt(String::length)
                .average()
                .orElse(0.0);

        System.out.println("Средняя длина: " + average);
        System.out.println();
    }

    // 5
    public static void task5() {
        System.out.println("List<String> input = List.of(\"apple\", \"pear\", \"apple\", \"banana\", \"pear\");" +
                " Устранение дубликатов и сортировка\n");
        List<String> input = List.of("apple", "pear", "apple", "banana", "pear");

        List<String> result = input.stream()
                .distinct()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());

        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 6
    public static void task6() {
        System.out.println("List<String> fruits = List.of(\"apple\", \"banana\", \"kiwi\"); Мапа\n");
        List<String> fruits = List.of("apple", "banana", "kiwi");

        Map<String, Integer> result = fruits.stream()
                .collect(Collectors.toMap(
                        fruit -> fruit,
                        String::length
                ));

        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 7
    public static void task7() {
        System.out.println("List<String> names = List.of(\"Alice\", \"Andrew\", \"Bob\", \"Charlie\", \"Catherine\");" +
                " Группировка по первой букве\n");
        List<String> names = List.of("Alice", "Andrew", "Bob", "Charlie", "Catherine");

        Map<Character, List<String>> result = names.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0)));

        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 8
    public static void task8() {
        System.out.println("List<String> names = List.of(\"Tom\", \"Jerry\", \"Spike\"); Сборка через запятую\n");
        List<String> names = List.of("Tom", "Jerry", "Spike");

        String result = names.stream()
                .collect(Collectors.joining(", "));

        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 9
    public static void task9() {
        System.out.println("List<String> sentences = List.of(\"Java is cool\", \"Streams are powerful\"); Все слова\n");
        List<String> sentences = List.of("Java is cool", "Streams are powerful");

        List<String> allWords = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .collect(Collectors.toList());

        System.out.println("Результат: " + allWords);
        System.out.println();
    }

    // 10
    public static void task10() {
        System.out.println("Самый дорогой продукт по категориям");

        record Product(String name, String category, double price) {}

        List<Product> products = List.of(
                new Product("Phone", "Electronics", 1200),
                new Product("TV", "Electronics", 1800),
                new Product("Apple", "Fruits", 2.5),
                new Product("Mango", "Fruits", 4.0)
        );

        Map<String, Product> result = products.stream()
                .collect(Collectors.toMap(
                        Product::category,
                        p -> p,
                        (p1, p2) -> p1.price() > p2.price() ? p1 : p2
                ));

        System.out.println("Результат: " + result);
        System.out.println();
    }

    // Интерфейсы

    // 11
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        return list.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    // 12
    public static <T, R> List<R> map(List<T> list, Function<T, R> mapper) {
        return list.stream()
                .map(mapper)
                .collect(Collectors.toList());
    }

    // 13
    public static <T> void forEach(List<T> list, Consumer<T> consumer) {
        list.stream().forEach(consumer);
    }

    // 14
    public static <T> List<T> generate(Supplier<T> supplier, int n) {
        return Stream.generate(supplier)
                .limit(n)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();

        System.out.println("Интерфейсы\n");

        // 1
        System.out.println("Predicate<String>, который проверяет, что строка не пуста и длиннее 3 символов.\n");
        Predicate<String> notEmptyAndLongerThan3 =
                s -> s != null && !s.isEmpty() && s.length() > 3;
        System.out.println("'test' -> " + notEmptyAndLongerThan3.test("test"));
        System.out.println("'hi' -> " + notEmptyAndLongerThan3.test("hi"));
        System.out.println();

        // 2
        System.out.println("Function<String, Integer>, возвращающую длину строки.\n");
        Function<String, Integer> stringLength = String::length;
        System.out.println("length of 'Hello' -> " + stringLength.apply("Hello"));
        System.out.println();

        // 3
        System.out.println("Supplier<UUID>, который возвращает новый UUID при каждом вызове.");
        Supplier<UUID> uuidSupplier = UUID::randomUUID;
        System.out.println("UUID 1: " + uuidSupplier.get());
        System.out.println("UUID 2: " + uuidSupplier.get());
        System.out.println();

        // 4
        System.out.println("Consumer<String>, который выводит строку в upper case.\n");
        Consumer<String> upperCasePrinter = s -> System.out.println(s.toUpperCase());
        upperCasePrinter.accept("hello");
        System.out.println();

        // 5
        System.out.println("BiFunction<Integer, Integer, Integer>, которая возвращает сумму двух чисел.\n");
        BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
        System.out.println("5 + 3 = " + sum.apply(5, 3));
        System.out.println();

        // 6
        System.out.println("Function<String, String> trim и Function<String, String> toUpperCase. Объедини их в" +
                " одну, " +
                "которая сначала обрезает пробелы, потом делает верхний регистр.");
        Function<String, String> trim = String::trim;
        Function<String, String> toUpperCase = String::toUpperCase;
        Function<String, String> trimAndUpper = trim.andThen(toUpperCase);
        System.out.println("'  hello  ' -> '" + trimAndUpper.apply("  hello  ") + "'");
        System.out.println();

        // 7
        System.out.println("Один Consumer печатает строку в консоль, второй — печатает длину строки. " +
                "Объедини их через andThen().\n");
        Consumer<String> printString = System.out::println;
        Consumer<String> printLength = s -> System.out.println("Length: " + s.length());
        Consumer<String> combined = printString.andThen(printLength);
        combined.accept("Java");
        System.out.println();

        // 8
        System.out.println("Создай Predicate<Integer> isEven и isPositive. Получи Predicate, который проверяет" +
                " \"нечётное или отрицательное\"");
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<Integer> oddOrNegative = isEven.negate().or(isPositive.negate());
        System.out.println("-3 is odd or negative -> " + oddOrNegative.test(-3));
        System.out.println("4 is odd or negative -> " + oddOrNegative.test(4));
        System.out.println();

        // 9
        System.out.println("BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b; " +
                "Function<Integer, String> toStr = x -> \"Result: \" + x; Используй andThen()," +
                " чтобы объединить в одну цепочку.\n");
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        Function<Integer, String> toStr = x -> "Result: " + x;
        BiFunction<Integer, Integer, String> multiplyAndFormat = multiply.andThen(toStr);
        System.out.println(multiplyAndFormat.apply(5, 3));
        System.out.println();

        // 10
        System.out.println("Создай UnaryOperator<String>, который добавляет \"!!!\" к строке.\n");
        UnaryOperator<String> addExclamation = s -> s + "!!!";
        System.out.println(addExclamation.apply("Hello"));
        System.out.println();

        // 11
        System.out.println("Создай метод filter(List<T> list, Predicate<T> predicate), " +
                "который вручную фильтрует коллекцию аналогично Stream API.\n");
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> evens = filter(nums, n -> n % 2 == 0);
        System.out.println("Чётные числа: " + evens);
        System.out.println();

        // 12
        System.out.println("Создай метод map(List<T> list, Function<T, R> mapper) " +
                "и преобразуй List<String> в List<Integer> (длины строк).\n");
        List<String> words = List.of("a", "bb", "ccc");
        List<Integer> lengths = map(words, String::length);
        System.out.println("Длины строк: " + lengths);
        System.out.println();

        // 13
        System.out.println("Создай метод forEach(List<T> list, Consumer<T> consumer) " +
                "и напечатай каждый элемент списка.\n");
        System.out.print("Элементы: ");
        forEach(List.of("A", "B", "C"), s -> System.out.print(s + " "));
        System.out.println("\n");

        // 14
        System.out.println("Напиши метод generate(Supplier<T> supplier, int n), который создаёт список " +
                "из n элементов, полученных от supplier.\n");
        List<Integer> randomNums = generate(() -> (int)(Math.random() * 100), 5);
        System.out.println("5 случайных чисел: " + randomNums);
    }
}