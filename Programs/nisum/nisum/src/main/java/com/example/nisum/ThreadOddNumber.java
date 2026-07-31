package com.example.nisum;

public class ThreadOddNumber extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running: " + Thread.currentThread().getName());
        for(int i = 0; i < 5; i++) {
            if(i % 2 != 0) {
                System.out.println("Odd number: " + i);
            }
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
    }
}
