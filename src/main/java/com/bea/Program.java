package com.bea;

public class Program {
    public static void main(String[] args) {

        Circle circle = new Circle("Blue", 2.3);
        System.out.printf("The circle area is approximately: %.2f and the color is: %s%n", circle.getArea(), circle.getColor());

        Rectangle rectangle = new Rectangle("Red", 3.12, 9.43);
        System.out.printf("The rectangle area is approximately: %.2f and the color is: %s", rectangle.getArea(), rectangle.getColor());
    }
}
