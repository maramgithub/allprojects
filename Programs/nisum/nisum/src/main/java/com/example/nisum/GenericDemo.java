package com.example.nisum;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class GenericDemo {
    public static void main(String[] args) {
        List<Integer> integerInstance = new ArrayList<>(10);
        integerInstance.add(10);
        integerInstance.add(20);
        integerInstance.add(30);

        integerInstance.stream().forEach(i -> System.out.println(i));

/*        List<Employee> employeeInstance = new ArrayList<>(10);
        employeeInstance.add(new Employee(1, "John", 50000));
        employeeInstance.add(new Employee(1, "John", 50000));

        List<Employee> resultList=employeeInstance.stream()
                .map(e -> e.getAge()>30)
                .collect(Collectors.toList())
                //.sorted(Comparator.comparing(Employee::getSalary))
                .sorted((e1, e2) -> e1.getSalary().compareTo(e2.getSalary()))
                .collect(Collectors.toList());*/
    }
}
