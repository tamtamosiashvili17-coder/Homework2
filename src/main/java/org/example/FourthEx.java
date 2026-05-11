package org.example;

public abstract class FourthEx {
    void printColor(){
        System.out.println("შენ მოგენიჭა წითელი");
    }
    int age;
    void printAge(){
        System.out.println("შენი ასაკი არის "  + age);
    }
    abstract void printName();
    abstract void printLastname();
}
