package org.example.op;

import java.util.Scanner;

public class Relational_op {
    public  void Comp_marks(){
        Scanner scr = new Scanner(System.in);

        System.out.print("Enter jonh's marks:");
        int jonh_marks = scr.nextInt();
        System.out.print("Enter sarah's marks:");
        int sarah_marks = scr.nextInt();
        if(jonh_marks>sarah_marks){
            System.out.println("John scored better.");
        }else if(sarah_marks>jonh_marks){
            System.out.println("Sarah scored better.");
        }
        else{
            System.out.println("both of them scored same.");
        }
    }
}
