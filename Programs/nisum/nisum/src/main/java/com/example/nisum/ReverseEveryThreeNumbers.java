package com.example.nisum;

import java.util.List;
import java.util.stream.Collectors;

public class ReverseEveryThreeNumbers {
    public static void main(String[] args) {
        List<Integer> integerList1 = List.of(1,2,3,4,5,6,7,8,9);
        List<Integer> result = integerList1.stream()
                .collect(Collectors.groupingBy(i -> (i - 1) / 3))
                .values()
                .stream()
                .flatMap(list -> list.stream().sorted((a, b) -> b - a))
                .toList();
        result.forEach(System.out::println);
    }
}
