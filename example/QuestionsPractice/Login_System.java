package org.example.QuestionsPractice;

import java.util.Scanner;

public class Login_System {
    public void login(){
        Scanner scr = new Scanner(System.in);
        String name = "Vaishnavi";
        int password = 4444;
        System.out.println("Enter your name:");
        String User_name  = scr.nextLine();

        if(User_name.equals(name)){
            System.out.println("Enter your password:");
            int  User_password  = scr.nextInt();

            if(User_password==password){
                System.out.println("Login successful.");
            }
            else{
                System.out.println("Wrong password.");
            }
        }
        else{
            System.out.println("Name is incorrect.");
        }
    }
}
