package com.example.demo;

public class Duck extends Animal implements Swimable,Flyable{

    @Override
    public void eat() {
        System.out.println("你管我，我次饭呢");
    }

    @Override
    public void fly() {
        System.out.println("你管我，我飞呢");

    }

    @Override
    public void swim() {
        System.out.println("你管我，我游泳呢");

    }
}

