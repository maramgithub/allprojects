package com.example.nisum;

import java.util.HashMap;
import java.util.Map;

public class IterationBehaviorHashMap {
    public static void main(String[] args) {
        //=====================================================
/*        Iteration Behavior
        HashMap*/
        Map<Integer, String> map1 = new HashMap<>();
        //map1.put(1, "Java");

        for(Integer key : map1.keySet()) {
            map1.put(4, "New");
        }

        map1.forEach((key, value) -> System.out.println("Key: " + key + ", Value: " + value));

/*        Throws:

        ConcurrentModificationException*/
    }
}
