package org.example;

public class fifthEx implements fifthExFirst,fifthExSecond,fifthExThird {
    @Override
    public double productPrice() {
        return 125.00;
    }

    @Override
    public String productCategory() {
        return "აქსესუარები";
    }

    @Override
    public void printProductType() {
        System.out.println("პროდუქტის ტიპი - პრემიუმი");
    }
}
