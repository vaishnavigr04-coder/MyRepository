package org.example.QuestionsPractice.GeometricShapes;

import java.util.Scanner;

public class Circle implements Shapes{

    @Override
    public void CalculateArea() {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter radius :");
        double r = s.nextDouble();
        double pi = 3.14;
        System.out.println("The area of Circle is: "+pi*r*r);
    }
}
