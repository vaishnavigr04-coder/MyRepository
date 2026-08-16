package org.example.QuestionsPractice;

public class Swap_numbers {
    public String with_temporary_var(int a,int b){
        int c = a+b;
        a=c-a;
        b=c-b;
        return("a="+a+"b="+b);
    }
    public String without_temporary_var(int a,int b){
        a=a^b;
        b=a^b;
        a=a^b;
        return("a="+a+"b="+b);

    }
}
