package com.bea;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {

    @Test
    void this_method_should_return_rectangle_area() {
        //arrange
        Rectangle rectangle = new Rectangle("Red", 3.1, 9.43);

        //act
        double expected = 3.1 * 9.43;

        //assert
        assertEquals(expected, rectangle.getArea(), 0.001);
    }
}