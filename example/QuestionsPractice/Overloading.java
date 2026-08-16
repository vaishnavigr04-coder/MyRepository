package org.example.QuestionsPractice;

public class Overloading {
    public void GreatNum(int a , int b){
        if (a>b){
            System.out.println(a+" is greater than "+b);
        }else{
            System.out.println(b+" is greater than "+a);
        }
    }
    public void GreatNum(int a,int b,int c){
        if (a>b & a>c){
            System.out.println(a+" is greater");
        }else if(b>a & b>c){
            System.out.println(b+" is greater");
        } else {
            System.out.println(c+" is greater");
        }
    }
}
