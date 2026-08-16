package org.example.QuestionsPractice;

public class Grades {
    public void getGrades(int marks){
        switch(
                (marks>90&&marks<=100)?0:
                    (marks<90&&marks>=80)?1:
                        (marks<80&&marks>=70)?2:
                            (marks<70&&marks>=60)?3:
                                (marks<60&&marks>50)?4:5
        ){
            case 0:{
                System.out.println("A+");
                break;
            }
            case 1:{
                System.out.println("A");
                break;
            }
            case 2:{
                System.out.println("B+");
                break;
            }
            case 3:{
                System.out.println("B");
                break;
            }
            case 4:{
                System.out.println("C");
                break;
            }
            case 5:{
                System.out.println("Failed.");
                break;
            }
        }
    }
}
