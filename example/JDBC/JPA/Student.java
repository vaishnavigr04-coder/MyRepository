package org.example.JDBC.JPA;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Student")
public class Student {
    @Id
    int id;
    String name;
    int marks;
    char grade;
    int CLASS;
    public Student(){}
    public Student(int id,String name,int CLASS,int marks,char grade){
        this.marks = marks;
        this.grade = grade;
        this.name = name;
        this.id = id;
        this.CLASS = CLASS;
    }
    public String getName(){
        return name;
    }
    public int getMarks(){
        return marks;
    }
    public int getID(){
        return id;
    }
    public char getGrade(){
        return grade;
    }
    public int getCLASS(){
        return CLASS;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setMarks(int marks){
        this.marks = marks;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setGrade(char grade){
        this.grade = grade;
    }
}
