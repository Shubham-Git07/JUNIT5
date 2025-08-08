package com.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalcTest {

	@Test
	void testDivide() {
		Calc c = new Calc();
		int actual = c.divide(10, 5);
		int expected = 2;
		assertEquals(expected, actual);
	}

	@Test
	void testReverse() {
		Calc c = new Calc();
		assertEquals("avaj", c.reverse("java"));
	}

}
