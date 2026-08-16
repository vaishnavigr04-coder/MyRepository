package org.example.QuestionsPractice;

import java.util.Scanner;

public class MyCalculator {
    Scanner s = new Scanner(System.in);
    static int total = 0;

    public MyCalculator(){

    }
    public int add() {
        while (s.hasNextInt()) {
            int Num = s.nextInt();
            total += Num;
        }
        return total;
    }
    public int sub() {
        while (s.hasNextInt()) {
            int Num = s.nextInt();
            total -= Num;
        }
        return total;
    }
    public int mul() {
        while (s.hasNextInt()) {
            int Num = s.nextInt();
            total *= Num;
        }
        return total;
    }
    public int div() {
        while (s.hasNextInt()) {
            int Num = s.nextInt();
            try {
                total /= Num;
            }catch (Exception e){
                System.out.println("Cannot divide by Zero.");
            }
        }
        return total;
    }
}

