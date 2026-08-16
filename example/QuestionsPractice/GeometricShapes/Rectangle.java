package org.example.QuestionsPractice.GeometricShapes;

import java.util.Scanner;

public class Rectangle implements Shapes{
    @Override
    public void CalculateArea() {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Height:");
        double h = s.nextDouble();
        System.out.println("Enter Width:");
        double w = s.nextDouble();
        System.out.println("The area of the Square is: "+h*w);
    }
}
