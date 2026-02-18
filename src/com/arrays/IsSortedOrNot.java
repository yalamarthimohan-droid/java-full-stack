package com.arrays;

public class IsSortedOrNot {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = {1,2,3,4,5,6};

		boolean isSorted = true;

		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] > arr[i + 1]) {
				isSorted = false;
				break;
			}
		}

		if (isSorted) {
			System.out.println("Array is sorted");
		} else {
			System.out.println("Array is not sorted");
		}
	}
}
