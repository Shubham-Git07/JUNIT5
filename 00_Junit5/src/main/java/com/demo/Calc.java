package com.demo;

public class Calc {

	public int divide(int num1, int num2) {
		return num1 / num2;
	}

	public String reverse(String str) {
		StringBuilder reversed = new StringBuilder();
		for (int i = str.length() - 1; i >= 0; i--) {
			reversed.append(str.charAt(i));
		}
		return reversed.toString();
	}

}
