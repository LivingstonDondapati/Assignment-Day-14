package com.codegnan.Patternexamples;

public class ButterflyPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int rows = 5;
		// upper part of the butterfly pattern
		for (int i = 1; i <= rows; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("*");

			}
			// inner for loop 2:print spaces n middle gap
			// the number spaces decreases as i increases
			// formula = 2*(rows-i);
			int spaces = 2 * (rows - i);
			for (int k = 1; k <= spaces; k++) {
				System.out.print(" ");

			}
			// inner loop 3
			for (int a = 1; a <= i; a++) {
				System.out.print("*");

			}
			System.out.println();
		}
		// lower part of the butterfly pattern
		for (int i = rows; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print("*");

			}
			// inner loop2 print spaces
			int spaces = 2 * (rows - i);
			for (int k = 1; k <= spaces; k++) {
				System.out.print(" ");
			}
			for (int a = 1; a <= i; a++) {

				System.out.print("*");
			}
			System.out.println();

		}
	}

}