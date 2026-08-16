package org.example.QuestionsPractice;

public class RevNum {
    public int ReverseNum(int n){

        int rev_num=0;
        while(n!=0){
            int n_modulo=n%10;
            rev_num=rev_num*10+n_modulo;
            n/=10;
        }
        return rev_num;


    }
}
//  zero=0;
//  12345/=10;
//  12345%10=a;
//  rev=zero*10+a;0*10+5;5*10+4;54*10+3;543*10+2;5432*10+1======54321;
