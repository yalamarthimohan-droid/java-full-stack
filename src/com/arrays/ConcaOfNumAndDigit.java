package com.arrays;

public class ConcaOfNumAndDigit {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { 1, 22, 345, 5678, 45 };
		int digit = 0;
		for (int i = 0; i < arr.length; i++) {

			digit = arr[i];
			int count = 0;
			while (digit > 0) {
				digit = digit / 10;
				count++;
			}
			System.out.println(arr[i] + "" + count);

		}

	}

}
