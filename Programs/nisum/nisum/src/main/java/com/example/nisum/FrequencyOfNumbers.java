package com.example.nisum;

import java.util.List;
import java.util.stream.Collectors;

public class FrequencyOfNumbers {
    public static void main(String[] args) {
        List<Integer> integerList = List.of(1, 2, 3, 4, 5, 1, 2, 3, 4, 5);
        integerList.stream().collect(Collectors.groupingBy(i -> i, java.util.stream.Collectors.counting()))
                .forEach((number, frequency) -> System.out.println("Number: " + number + ", Frequency: " + frequency));

    }
}
