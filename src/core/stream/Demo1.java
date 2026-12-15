package core.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Demo1 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println(evenSquares); // Output: [4, 16, 36]
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Anna");

        Map<Character,List<String>>  namesGrouped = names.stream().collect(Collectors.groupingBy(name -> name.charAt(0)));

        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
        Map<String,Long> wordsCount = words.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(wordsCount);

    }
}