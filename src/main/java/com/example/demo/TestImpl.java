package com.example.demo;

public class TestImpl {
    public static void letItSwim(Flyable s) {
        System.out.println("!!!");
        s.fly();
    }

    public static void main(String[] args) {
        Duck d = new Duck();
        letItSwim(d);
    }
}

