package com.example.nisum;

public class ThreadPrograms {
    public static void main(String[] args) {
       new ThreadOddNumber().start();
       new ThreadEvenNumber().start();
    }
}
