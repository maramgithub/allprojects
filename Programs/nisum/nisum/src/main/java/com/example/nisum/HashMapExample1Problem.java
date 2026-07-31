package com.example.nisum;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample1Problem {
    public static void main(String[] args) {
        //Problem with HashMap in Multithreading
        Map<Integer, Integer> map = new HashMap<>();

        Runnable task = () -> {
            for(int i = 0; i < 1000; i++) {
                map.put(i, i);
            }
        };

        new Thread(task).start();
        new Thread(task).start();

        map.forEach((key, value) -> System.out.println("Key: " + key + ", Value: " + value));

        /*Issues:

        Data inconsistency
        Lost updates
        Infinite loop (in older Java versions)
        Unpredictable results*/
    }
}
