package org.example.QuestionsPractice;

public class Movies {
    public void genreCode(int code){
        switch(code){
            case 1:{
                System.out.println("1 for Action movies.");
                break;
            }
            case 2:{
                System.out.println("2 for Comedy movies.");
                break;
            }
            case 3:{
                System.out.println("3 for Drama movies.");
                break;
            }
            default:{
                System.out.println("Enter a valid code.");
                break;
            }
        }
    }
}
