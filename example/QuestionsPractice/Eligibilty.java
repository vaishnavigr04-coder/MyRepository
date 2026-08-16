package org.example.QuestionsPractice;

public class Eligibilty {
    public void Age_License(int age,boolean license){
        if(age>=18 && license){
            System.out.println("You can drive.");
        } else if (age>=18 && !license) {
            System.out.println("You dont have a licence.You cannot drive.");
        }
        else {
            System.out.println("You cannot drive.");
        }
    }
}
