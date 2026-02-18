package com.arrays;

public class SaparationOfArr {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { 0,0,1, 2, 0, 0, 4, 5, 3 };
		int num = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				int temp = arr[i];
				arr[i] = arr[num];
				arr[num] = temp;
				num++;

			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
