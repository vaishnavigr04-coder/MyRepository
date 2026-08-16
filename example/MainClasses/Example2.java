package org.example.MainClasses;

import org.example.Interfaces.Interfaces;

public class Example2 implements Interfaces {
     public int My_password=487;
    public void Print(String val){
        System.out.println(val);
    }
    public void cook( String foodItem){
        System.out.println("Cooking"+foodItem);
    }
    public void cook(int min){
        System.out.println("I will cook for "+min+" minutes");
    }

    @Override
    public void AnyWork() {
        System.out.println("do something");
    }

    @Override
    public void MakeSounds() {
        System.out.println("meow...");
    }

    @Override
    public void add(int a, int b) {
        System.out.println(a+b);
    }
}
