package com.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ShapeTest {

	Shape shape = new Shape();

	@Test
	void testComputeSquareArea() {
		assertEquals(25, shape.computeSquareArea(5));
	}

	@Test
	void testComputeCircleArea() {
		assertEquals(78.5, shape.computeCircleArea(5), "wrong calculations");
	}

	@Test
	void testComputeCircleArea_Supplier() {
		assertEquals(75.5, shape.computeCircleArea(5), () -> "wrong calculations");
	}

}
