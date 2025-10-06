package com.mycompany.inheritance;

public class Cat extends Animal {

    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public String speak() {
        return "meow";
    }

    @Override
    public String move() {
        return "prowl";
    }

    // Q3: Describe method using super.basicInfo()
    public String describe() {
        return "Cat " + super.basicInfo() + " likes to " + move();
    }
}
