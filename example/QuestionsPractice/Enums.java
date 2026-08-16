package org.example.QuestionsPractice;

public enum Enums {
    January,
    February,
    March,
    ;


    public class Loops {
        public void ForLoop(){
            for(int i = 1;i<=5;i++){
                System.out.println(i +":");
                for(int j = 1;j<=5;j++){
                    System.out.print(j+"-");
                    for(int k = 1;k<=2;k++){
                        System.out.print(k+",");
                    }
                    System.out.println();
                }
            }
        }
        }
}
