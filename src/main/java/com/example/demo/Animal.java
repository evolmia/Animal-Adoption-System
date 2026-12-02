package com.example.demo;

public abstract class Animal {
    String name;
    public void sleep(){
        System.out.println("正在睡觉");
    }
    public abstract void eat();
}
