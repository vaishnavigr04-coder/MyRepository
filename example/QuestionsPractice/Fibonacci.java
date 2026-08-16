package org.example.QuestionsPractice;

public class Fibonacci {
    public void FibonacciSeries(int n) {

        /*int FirstTerm=1;
        int SecTerm=0;
        int ThirdTerm;
        System.out.print(SecTerm+" ");
        System.out.print(FirstTerm+" ");
        for(int i =1;i<=n;i++){
            ThirdTerm=FirstTerm+SecTerm;
            System.out.print(ThirdTerm+" ");
            SecTerm=FirstTerm;
            FirstTerm=ThirdTerm;

        }*/
int a=1;
int b=0;
System.out.print(b+" ");
int i = 1;
while(i<=n){
    int c=a+b;
    System.out.print(c+" ");
    a=b;
    b=c;
    i++;
}



    }
}

