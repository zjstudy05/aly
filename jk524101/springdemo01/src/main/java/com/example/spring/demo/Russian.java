package com.example.spring.demo;

public class Russian implements  Person{
    private  String drink;

//    public String getDrink() {
//        return drink;
//    }
//
//    public void setDrink(String drink) {
//        this.drink = drink;
//    }
//
    public Russian() {
    }

    public Russian(String drink) {
        this.drink = drink;
    }

    @Override
    public void drink() {
        System.out.println("俄罗斯人喝"+drink+".");
    }
}
