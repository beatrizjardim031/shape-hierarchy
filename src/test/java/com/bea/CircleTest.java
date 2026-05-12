package com.bea;

import static org.junit.jupiter.api.Assertions.*;

class CircleTest {

    @org.junit.jupiter.api.Test
    void this_method_should_return_circle_area() {
        // arrange
        Circle circle = new Circle("Blue", 2.3);

        // act
        double expected = Math.PI * 2.3 * 2.3;

        //assert
        assertEquals(expected, circle.getArea(), 0.001);


    }
}