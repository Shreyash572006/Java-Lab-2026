/*
Implement Following:
a. Create abstract class shapes with dim1, dim2 variables and abstract area() method.
Class
b. rectangle and triangle inherits shape class. Calculate area of rectangle and triangle
*/

import java.util.Scanner;

abstract class Shape {
    double dim1, dim2;

    Shape(double d1, double d2) {
        dim1 = d1;
        dim2 = d2;
    }

    abstract double area();
}

class Rectangle extends Shape {
    Rectangle(double l, double b) {
        super(l, b);
    }

    double area() {
        return dim1 * dim2;
    }
}

class Triangle extends Shape {
    Triangle(double b, double h) {
        super(b, h); 
    }

    double area() {
        return 0.5 * dim1 * dim2;
    }
}

public class ShapesDemo {
    public static void main(String[] args) {
        Shape r = new Rectangle(55, 45);
        Shape t = new Triangle(44, 24);

        System.out.println("Rectangle Area: " + r.area() + " sq. units");
        System.out.println("Triangle Area: " + t.area() + " sq. units");
    }
}
