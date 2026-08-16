package org.example.QuestionsPractice;

public class Fact {
    public int Factorial(int n){
//        int sum=1;
//        for(int i=1;i<=n;i++){
//          sum*=i;
//        }
//        return sum;

        int i=1;
        int fact = 1;
        while(i<=n){
            fact*=i;
            i++;
        }
        return fact;
    }

}
