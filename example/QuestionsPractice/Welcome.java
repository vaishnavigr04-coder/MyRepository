package org.example.QuestionsPractice;

import java.util.Scanner;

public class Welcome {
    public void  welcome_msg(){
        Scanner scr = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = scr.nextLine();
        //String hobby = scr.nextLine();
        System.out.print("Welcome "+name+" !");
    }
}
