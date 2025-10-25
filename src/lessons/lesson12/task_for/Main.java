package lessons.lesson12.task_for;


import java.util.*;

public class Main {

    // 1
    public static void task1() {
        System.out.println("List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);\n");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> result = new ArrayList<>();

        for (Integer num : numbers) {
            if (num % 2 == 0) {
                result.add(num * num);
            }
        }
        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 2
    public static void task2() {
        System.out.println("List<String> words = List.of(\"apple\", \"banana\", \"pear\", \"pineapple\"); Длиннее 5-ти\n ");
        List<String> words = List.of("apple", "banana", "pear", "pineapple");
        int count = 0;

        for (String word : words) {
            if (word.length() > 5) {
                count++;
            }
        }
        System.out.println("Количество: " + count);
        System.out.println();
    }

    // 3
    public static void task3() {
        System.out.println("List<Integer> nums = List.of(10, 2, 33, 4, 25); Максимальное число\n");
        List<Integer> nums = List.of(10, 2, 33, 4, 25);
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (Integer num : nums) {
            if (num > max) max = num;
            if (num < min) min = num;
        }
        System.out.println("Max = " + max + ", Min = " + min);
        System.out.println();
    }

    // 4
    public static void task4() {
        System.out.println("List<String> names = List.of(\"Alice\", \"Bob\", \"Charlie\", \"David\"); Средняя длина\n");
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");
        int totalLength = 0;

        for (String name : names) {
            totalLength += name.length();
        }
        double average = (double) totalLength / names.size();
        System.out.println("Средняя длина: " + average);
        System.out.println();
    }

    // 5
    public static void task5() {
        System.out.println("List<String> input = List.of(\"apple\", \"pear\", \"apple\", \"banana\", \"pear\");" +
                " Устранение дубликатов и сортировка\n");
        List<String> input = List.of("apple", "pear", "apple", "banana", "pear");
        Set<String> uniqueSet = new LinkedHashSet<>(input);
        List<String> result = new ArrayList<>(uniqueSet);

        for (int i = 0; i < result.size() - 1; i++) {
            for (int j = 0; j < result.size() - i - 1; j++) {
                if (result.get(j).length() > result.get(j + 1).length()) {
                    String temp = result.get(j);
                    result.set(j, result.get(j + 1));
                    result.set(j + 1, temp);
                }
            }
        }
        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 6
    public static void task6() {
        System.out.println("List<String> fruits = List.of(\"apple\", \"banana\", \"kiwi\"); Мапа\n");
        List<String> fruits = List.of("apple", "banana", "kiwi");
        Map<String, Integer> result = new HashMap<>();

        for (String fruit : fruits) {
            result.put(fruit, fruit.length());
        }
        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 7
    public static void task7() {
        System.out.println("List<String> names = List.of(\"Alice\", \"Andrew\", \"Bob\", \"Charlie\", \"Catherine\");" +
                " Группировка по первой букве\n");
        List<String> names = List.of("Alice", "Andrew", "Bob", "Charlie", "Catherine");
        Map<Character, List<String>> result = new HashMap<>();

        for (String name : names) {
            char firstLetter = name.charAt(0);
            result.computeIfAbsent(firstLetter, k -> new ArrayList<>()).add(name);
        }
        System.out.println("Результат: " + result);
        System.out.println();
    }

    // 8
    public static void task8() {
        System.out.println("List<String> names = List.of(\"Tom\", \"Jerry\", \"Spike\"); Сборка через запятую\n");
        List<String> names = List.of("Tom", "Jerry", "Spike");
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < names.size(); i++) {
            sb.append(names.get(i));
            if (i < names.size() - 1) {
                sb.append(", ");
            }
        }
        System.out.println("Результат: " + sb.toString());
        System.out.println();
    }

    // 9
    public static void task9() {
        System.out.println("List<String> sentences = List.of(\"Java is cool\", \"Streams are powerful\"); Все слова\n");
        List<String> sentences = List.of("Java is cool", "Streams are powerful");
        List<String> allWords = new ArrayList<>();

        for (String sentence : sentences) {
            String[] words = sentence.split(" ");
            allWords.addAll(Arrays.asList(words));
        }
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

        Map<String, Product> result = new HashMap<>();

        for (Product product : products) {
            if (!result.containsKey(product.category()) ||
                    result.get(product.category()).price() < product.price()) {
                result.put(product.category(), product);
            }
        }
        System.out.println("Результат: " + result);
        System.out.println();
    }

    // Интерфейсы

    // 11
    public static <T> List<T> filter(List<T> list, java.util.function.Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // 12
    public static <T, R> List<R> map(List<T> list, java.util.function.Function<T, R> mapper) {
        List<R> result = new ArrayList<>();
        for (T item : list) {
            result.add(mapper.apply(item));
        }
        return result;
    }

    // 13
    public static <T> void forEach(List<T> list, java.util.function.Consumer<T> consumer) {
        for (T item : list) {
            consumer.accept(item);
        }
    }

    // 14
    public static <T> List<T> generate(java.util.function.Supplier<T> supplier, int n) {
        List<T> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(supplier.get());
        }
        return result;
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
        java.util.function.Predicate<String> notEmptyAndLongerThan3 =
                s -> s != null && !s.isEmpty() && s.length() > 3;
        System.out.println("'test' -> " + notEmptyAndLongerThan3.test("test"));
        System.out.println("'hi' -> " + notEmptyAndLongerThan3.test("hi"));
        System.out.println();

        // 2
        System.out.println("Function<String, Integer>, возвращающую длину строки.\n");
        java.util.function.Function<String, Integer> stringLength = String::length;
        System.out.println("length of 'Hello' -> " + stringLength.apply("Hello"));
        System.out.println();

        // 3
        System.out.println("Supplier<UUID>, который возвращает новый UUID при каждом вызове.");
        java.util.function.Supplier<UUID> uuidSupplier = UUID::randomUUID;
        System.out.println("UUID 1: " + uuidSupplier.get());
        System.out.println("UUID 2: " + uuidSupplier.get());
        System.out.println();

        // 4
        System.out.println("Consumer<String>, который выводит строку в upper case.\n");
        java.util.function.Consumer<String> upperCasePrinter = s -> System.out.println(s.toUpperCase());
        upperCasePrinter.accept("hello");
        System.out.println();

        // 5
        System.out.println("BiFunction<Integer, Integer, Integer>, которая возвращает сумму двух чисел.\n");
        java.util.function.BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
        System.out.println("5 + 3 = " + sum.apply(5, 3));
        System.out.println();

        // 6
        System.out.println("Function<String, String> trim и Function<String, String> toUpperCase. Объедини их в" +
                " одну, " +
                "которая сначала обрезает пробелы, потом делает верхний регистр.");
        java.util.function.Function<String, String> trim = String::trim;
        java.util.function.Function<String, String> toUpperCase = String::toUpperCase;
        java.util.function.Function<String, String> trimAndUpper = trim.andThen(toUpperCase);
        System.out.println("'  hello  ' -> '" + trimAndUpper.apply("  hello  ") + "'");
        System.out.println();

        // 7
        System.out.println("Один Consumer печатает строку в консоль, второй — печатает длину строки. " +
                "Объедини их через andThen().\n");
        java.util.function.Consumer<String> printString = System.out::println;
        java.util.function.Consumer<String> printLength = s -> System.out.println("Length: " + s.length());
        java.util.function.Consumer<String> combined = printString.andThen(printLength);
        combined.accept("Java");
        System.out.println();

        // 8
        System.out.println("Создай Predicate<Integer> isEven и isPositive. Получи Predicate, который проверяет" +
                " \"нечётное или отрицательное\"");
        java.util.function.Predicate<Integer> isEven = n -> n % 2 == 0;
        java.util.function.Predicate<Integer> isPositive = n -> n > 0;
        java.util.function.Predicate<Integer> oddOrNegative = isEven.negate().or(isPositive.negate());
        System.out.println("-3 is odd or negative -> " + oddOrNegative.test(-3));
        System.out.println("4 is odd or negative -> " + oddOrNegative.test(4));
        System.out.println();

        // 9
        System.out.println("BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b; " +
                "Function<Integer, String> toStr = x -> \"Result: \" + x; Используй andThen()," +
                " чтобы объединить в одну цепочку.\n");
        java.util.function.BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        java.util.function.Function<Integer, String> toStr = x -> "Result: " + x;
        java.util.function.BiFunction<Integer, Integer, String> multiplyAndFormat = multiply.andThen(toStr);
        System.out.println(multiplyAndFormat.apply(5, 3));
        System.out.println();

        // 10
        System.out.println("Создай UnaryOperator<String>, который добавляет \"!!!\" к строке.\n");
        java.util.function.UnaryOperator<String> addExclamation = s -> s + "!!!";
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
