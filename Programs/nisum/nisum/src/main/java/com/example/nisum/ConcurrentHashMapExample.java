package com.example.nisum;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args) {
        Map<Integer, Integer> map = new ConcurrentHashMap<>();

        Runnable task = () -> {
            for(int i = 0; i < 1000; i++) {
                map.put(i, i);
            }
        };

        new Thread(task).start();
        new Thread(task).start();

        map.forEach((key, value) -> System.out.println("Key: " + key + ", Value: " + value));
        /*
        Safe because:

        Multiple threads can read simultaneously.
                Updates are synchronized internally.
                No data corruption.*/
        }
}
