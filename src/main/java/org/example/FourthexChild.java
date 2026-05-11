package org.example;

public class FourthexChild extends FourthEx{
    String name;
    String lastName;
    public String courseName;
    private int Salary;

    @Override
    void printName() {
        System.out.println("სახელი არის " + name);
    }

    @Override
    void printLastname() {
        System.out.println("გვარი არის " + lastName);
    }

    public void setSalary(int salary){
        if (salary > 3000) {
            System.out.println(salary);
        }else {
            System.out.println("თქვენ არ გაქვთ საკმარისი ანაზღაურება");
        }
    }
}
