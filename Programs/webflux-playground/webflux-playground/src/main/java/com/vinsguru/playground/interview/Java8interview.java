package com.vinsguru.playground.interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8interview {
    public static void main(String[] args) {
        //remove duplicates from a list of integers using Java 8 streams
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 1, 2, 3);
        list.stream().distinct()
                .forEach(System.out::println);

        //frequency of each element in a list of integers using Java 8 streams
        list.stream()
                .distinct()
                .forEach(i -> System.out.println(i + " : " + list.stream().filter(x -> x.equals(i)).count()));

        list.stream().collect(
                java.util.stream.Collectors.groupingBy(
                        java.util.function.Function.identity(),
                        java.util.stream.Collectors.counting()
                )
        ).forEach((k, v) -> System.out.println(k + " : " + v));

        //sort a list of string by length using Java 8 streams
        List<String> list2 = Arrays.asList("abide", "ab", "abc", "abed", "a");
        List<String> list2String=list2.stream()
                .sorted((java.util.Comparator.comparingInt(String::length)))
                .toList();
        list2String.forEach(System.out::println);

        List<Employee> listEmployee = Arrays.asList(
                new Employee(1, "John", 80),
                new Employee(2, "David", 90),
                new Employee(3, "John", 70),
                new Employee(4, "David", 85)
        );
        listEmployee.stream().sorted(
                Comparator.comparing(Employee::getName)
                        .thenComparing(Employee::getMarks)
        ).forEach(System.out::println);


        List<Integer> integerList = List.of(1, 2, 3, 4, 5, 1, 2, 3, 4, 5);
        integerList
                .stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .forEach((number, frequency) -> System.out.println("Number: " + number + ", Frequency: " + frequency));

        String str = "Java Programming";
        str
                .chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> System.out.println("Character: " + entry.getKey() + ", Frequency: " + entry.getValue()));

        String a=str
                .chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(entry -> entry.getKey())
                .findFirst().map(c -> String.valueOf(c))
                .orElse("");


        CompletableFuture<String> future =
                CompletableFuture
                        .supplyAsync(() -> "Java")
                        .thenApply(s -> s + " 21")
                        .thenApply(String::toUpperCase);

        System.out.println(future.join());

    }
}
