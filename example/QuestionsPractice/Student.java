package org.example.QuestionsPractice;
import java.util.*;
import java.lang.*;
import java.util.Comparator;
import java.util.Scanner;

public class Student implements Comparator<Student> {

    Scanner s = new Scanner(System.in);
    private String name;
    private double marks;
    private int id;
    public Student(){}

    public Student(String name, int id, double marks) {
        this.name=name;
        this.id=id;
        this.marks=marks;
    }

    public String GetName(){
        return this.name;
    }
    public int GetID(){
        return this.id;
    }
    public double GetMarks(){
        return this.marks;
    }
    @Override
    public int compare(Student a , Student b){
        if(a.marks!=b.marks){
            return Double.compare(b.marks,a.marks);
        }else if(!a.name.equals(b.name)){
            return b.name.compareTo(a.name);
        }
        return Integer.compare(a.id,b.id);
    }
}
