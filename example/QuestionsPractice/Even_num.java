package org.example.QuestionsPractice;

public class Even_num {
    public void even(int n){
        for(int i = 1 ;i<=n;i++){
            if(i%2==0){
                System.out.println(i);
            }
            if(i%5==0){
                break;
            }
        }
    }
}
