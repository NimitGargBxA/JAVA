package Streams;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class first {
    static void main(String[] args) {
//         List <Integer> list1 = Arrays.asList(1, 2, 3);
//         System.out.println(list1.stream());
//         System.out.println(Stream.of(list1));
//
//         int[] arr = new int[5];
//         arr[0] = 1;
//         System.out.println(Arrays.stream(arr));
//
//         List <Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//         for(int i: l1){
//             if(i % 2 == 0){
//                System.out.print(i + " ");
//             }
//         }

//         Intermediate Operations are those which can be chained further using other
//         functions whereas terminal Operations are those which are used to end the chain.

//         Intermediate Operations are lazy loading Operations.

//         l1 = l1.stream().filter(a -> a % 2 == 0).toList();
//         System.out.println(l1);
//
//         l1 = l1.stream().filter(a -> a % 2 == 1).map(b -> b * 2).toList();
//         System.out.println(l1);
//
//         List<Integer> l2 = new ArrayList<>(l1);
//         l2.add(2);
//         l2.add(4);
//
//         System.out.println(l2.stream().distinct().sorted((a, b) -> b - a).toList());
//
//         System.out.println(l2.stream().count());
//
//         System.out.println(l2.stream().map(a -> a * 2).toList());
//
//         System.out.println(l2.stream().reduce(1, (a, b) -> a * b));
//
//         List<String> l3 = Arrays.asList("abc", "def", "ghi", "jkl");
//
//         System.out.println(l3.stream().map(String::toUpperCase).toList());
//
//         System.out.println(l3.stream().filter(a -> a.charAt(0) == 'a').count());
//
//         List<List<Integer>> l4 = List.of(l1, l2);
//         System.out.println(l4);
//
//         l4.stream().flatMap(Collection::stream).forEach(System.out::println);
//
//         Map<String, List<Integer>> mpp = l2.stream().collect(
//         Collectors.groupingBy(n -> n % 2 == 0 ? "Even" : "Odd")
//         );
//
//         System.out.println(mpp);
//
//         Map<String, Long> mp = l2.stream().collect(
//         Collectors.groupingBy(n -> n % 2 == 0 ? "Even" : "Odd",
//         Collectors.counting()
//         )
//         );
//
//         System.out.println(mp);
//
//         List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14,
//         15, 16, 17, 18);
//         // list.add(1);
//         // System.out.println(list);
//
//         list.parallelStream().
//         forEach(n ->
//         System.out.println(n + ":" + Thread.currentThread().getName()
//         )
//         );
//
//         list.stream().
//         forEach(n ->
//         System.out.println(n + ":" + Thread.currentThread().getName()
//         )
//         );
//
//         List<Integer> res = List.of(1, 2, 3, 4, 5, 6).parallelStream().filter(n -> n
//         % 2 == 0).collect(Collectors.toList());
//         System.out.println(res);
//
//         List<Integer> f = List.of(1, 2, 3, 1, 2, 4, 5).stream().distinct().toList();
//         System.out.println(f);
//
//        List<Integer> l = List.of(1, 2, 3, 1, 2, 4);
//         Set<Integer> seen = new HashSet<>();
//         l.stream().filter(
//         e -> !seen.add(e)).collect(Collectors.toSet()
//         ).forEach(System.out::println);
//
//        System.out.println(l.stream()
//                .distinct()
//                .sorted((a, b) -> b - a)
//                .skip(1)
//                .limit(1)
//                .toList());
//
//        System.out.println(Stream.of(1, 2, 1, 2, 3)
//                .distinct()
//                .sorted((a, b) -> b - a)
//                .skip(1)
//                .limit(1)
//                .findFirst()
//                .get());
//
//        String word = "I am working at accolite accolite has hired me";
//        String[] words = word.split(" ");
//        Map<String, Long> wordMap = Arrays.stream(words).collect(Collectors.groupingBy(
//                w -> w, Collectors.counting()));
//
//        System.out.println(wordMap);
    }
}
