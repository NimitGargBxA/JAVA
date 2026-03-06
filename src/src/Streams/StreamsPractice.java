package Streams;

import java.util.*;
import java.util.stream.Collectors;

public class StreamsPractice {
    static void main(String[] args) {
        System.out.println("------------------------------------------------");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        numbers = numbers.stream().filter(a -> a % 2 == 0).map(a -> a * a).toList();
        System.out.println("Squares of even numbers: " + numbers);

        System.out.println("------------------------------------------------");

        List<String> words = new ArrayList<>();
        words.add("abc");
        words.add("xyz");
        words.add("xads");
        words.add("bfs");
        words.add("xyz");
        words.add("xads");
        words.add("bfs");

        System.out.println("Words sorted alphabetically:");
        words.stream().sorted().forEach(System.out::println);

        System.out.println("------------------------------------------------");

        System.out.println("Words sorted by length (lambda comparator):");
        words.stream().sorted((s1, s2) -> Integer.compare(s1.length(), s2.length())).forEach(System.out::println);

        System.out.println("------------------------------------------------");

        System.out.println("Words sorted by length (Comparator.comparingInt):");
        words.stream().sorted(Comparator.comparingInt(String::length)).forEach(System.out::println);

        System.out.println("------------------------------------------------");

        System.out.println("Distinct words:");
        words.stream().distinct().toList().forEach(System.out::println);

        System.out.println("------------------------------------------------");

        System.out.println("First 3 words:");
        words.stream().limit(3).forEach(System.out::println);

        System.out.println("------------------------------------------------");

        System.out.println("Words after skipping first 2:");
        words.stream().skip(2).forEach(System.out::println);

        System.out.println("------------------------------------------------");

        List<List<String>> multiList = new ArrayList<>();
        multiList.add(words);
        multiList.add(words);

        System.out.println("Flattened list of words:");
        multiList.stream().flatMap(List::stream).toList().forEach(System.out::println);

        System.out.println("------------------------------------------------");

        System.out.println("Words converted to uppercase:");
        words.stream().map(String::toUpperCase).forEach(System.out::println);

        System.out.println("------------------------------------------------");

        words = words.stream().map(String::toUpperCase).toList();
        System.out.println("Words list after converting to uppercase: " + words);

        System.out.println("------------------------------------------------");

        System.out.println("Words starting with 'A':");
        words.stream().filter((w) -> w.charAt(0) == 'A').sorted().forEach(System.out::println);

        System.out.println("------------------------------------------------");

        String combined = words.stream().collect(Collectors.joining(", "));
        System.out.println("Combined words: " + combined);

        System.out.println("------------------------------------------------");

        Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
        sum.ifPresent(integer -> System.out.println("Sum of numbers: " + integer));

        System.out.println("------------------------------------------------");

        int maxNumber = numbers.stream().max(Comparator.naturalOrder()).get();
        System.out.println("Max number: " + maxNumber);

        System.out.println("------------------------------------------------");

        int minNumber = numbers.stream().min(Comparator.naturalOrder()).get();
        System.out.println("Min number: " + minNumber);

        System.out.println("------------------------------------------------");

        System.out.println("Numbers list: " + numbers);

        long greaterThanTen = numbers.stream().filter((a) -> a > 10).count();
        System.out.println("Count of numbers greater than 10: " + greaterThanTen);

        System.out.println("------------------------------------------------");

        long firstNumber = numbers.stream().findFirst().get();
        System.out.println("First number: " + firstNumber);

        System.out.println("------------------------------------------------");

        long randomNumber = numbers.parallelStream().findAny().get();
        System.out.println("Random number from parallel stream: " + randomNumber);

        System.out.println("------------------------------------------------");

        long amyNumber = numbers.stream().findAny().get();
        System.out.println("Any number from sequential stream: " + amyNumber);

        System.out.println("------------------------------------------------");

        boolean evenExist = numbers.stream().anyMatch((a) -> a % 3 == 0);
        System.out.println("Any number divisible by 3 exists: " + evenExist);

        System.out.println("------------------------------------------------");

        boolean allPositive = numbers.stream().allMatch((a) -> a > 0);
        System.out.println("All numbers are positive: " + allPositive);

        System.out.println("------------------------------------------------");

        boolean noneNegative = numbers.stream().noneMatch((a) -> a < 0);
        System.out.println("No numbers are negative: " + noneNegative);

        System.out.println("------------------------------------------------");

        List<Employees> employees = Arrays.asList(
                new Employees("Alice", "HR"),
                new Employees("Bob", "IT"),
                new Employees("Charlie", "HR"),
                new Employees("David", "Finance"),
                new Employees("Eve", "IT"));

        Map<String, List<Employees>> grouped = employees.stream()
                .collect(Collectors.groupingBy((emp) -> emp.department));

        System.out.println("Employees grouped by department: " + grouped);

        System.out.println("------------------------------------------------");

        Map<String, Employees> convertToMap = employees.stream().collect(Collectors.toMap(
                Employees::getName,
                emp -> emp));
        System.out.println("Employees converted to Map: " + convertToMap);

        System.out.println("------------------------------------------------");

        Map<String, Long> countPerDept = employees.stream()
                .collect(Collectors.groupingBy(emp -> emp.department, Collectors.counting()));

        System.out.println("Employee count per department: " + countPerDept);

        System.out.println("------------------------------------------------");

        Map<Boolean, List<Integer>> partitioned = numbers.stream()
                .collect(Collectors.partitioningBy(a -> a % 2 == 0));

        System.out.println("Even numbers: " + partitioned.get(true));
        System.out.println("Odd numbers: " + partitioned.get(false));

        System.out.println("------------------------------------------------");

        System.out.println("Numbers printed with thread names (parallel stream):");
        numbers.parallelStream().
                forEach(n ->
                        System.out.println(n + ":" + Thread.currentThread().getName()));

        System.out.println("------------------------------------------------");

        List<Employe> employes = Arrays.asList(
                new Employe("Alice", "HR", 50000),
                new Employe("Bob", "IT", 70000),
                new Employe("Charlie", "IT", 80000),
                new Employe("David", "Finance", 60000),
                new Employe("Eve", "HR", 55000)
        );

        Optional<Map.Entry<String, Double>> result =
                employes.stream()
                        .collect(Collectors.groupingBy(
                                Employe::getDepartment,
                                Collectors.averagingDouble(Employe::getSalary)
                        )).entrySet().stream().max(Map.Entry.comparingByValue());

        result.ifPresent(e ->
                System.out.println(
                        "Department with highest average salary: "
                                + e.getKey() + " -> " + e.getValue()
                )
        );

        List<String> sentences = Arrays.asList(
                "java streams are powerful",
                "streams can simplify code",
                "code with streams is elegant"
        );

        String.join(" ", sentences);

    }
}
