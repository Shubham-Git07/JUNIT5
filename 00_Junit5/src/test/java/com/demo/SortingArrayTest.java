package com.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SortingArrayTest {
	SortingArray arr = new SortingArray();

	@Test
	void testSortingArray_Exception() {
//		int[] unsorted = { 2, 1, 4 };
		int[] unsorted = null;
		int[] sortedArray = arr.sortArray(unsorted);

		for (int ele : sortedArray) {
			System.out.println(ele);
		}
	}

	
}
