package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Student object1 = new Student();
    object1.name = "თამთა";
    object1.age = 29;
    object1.courseName = "Automation";
    object1.printStudentInfo();
    object1.printInfo();

    Cat object2 = new Cat();
    object2.makeSound();

    FourthexChild object3 = new FourthexChild();
    object3.name = "გიორგი";
    object3.lastName = "მოსიაშვილი";
    object3.age = 30;
    object3.setSalary(4000);
    object3.printLastname();
    object3.printName();
    object3.printAge();
    object3.printColor();

    fifthEx object4 = new fifthEx();
    object4.printProductType();
        System.out.println(object4.productCategory());
        System.out.println(object4.productPrice());

        sixthEx object5 = new sixthEx();
        int [] numbers = {56,89,39,20,50};
        String [] names ={"Tamta", "Lela", "Giorgi", "Alex"};
        object5.printArrey(numbers);
        object5.printArrey(names);
    }


}