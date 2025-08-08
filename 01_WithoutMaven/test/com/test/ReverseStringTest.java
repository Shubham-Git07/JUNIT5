package com.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.demo.ReverseString;

class ReverseStringTest {

	@Test
	void test() {
		ReverseString rev = new ReverseString();
		assertEquals("avaj", rev.reverse("java"));
		assertEquals("neilA", rev.reverse("Alien"));
	}

}
