package com.arrays;

public class FindThesecLarg {

	public static void main(String[] args) {

	    System.out.println("main method started");

	    int[] arr = { 5, 4, 6, 3, 7, 8, 2 };

	    int max = arr[0];
	    int secmax = Integer.MIN_VALUE;

	    for (int i = 1; i < arr.length; i++) {

	        if (arr[i] > max) {
	            secmax = max;   // old max becomes second max
	            max = arr[i];   // update max
	        } 
	        else if (arr[i] > secmax && arr[i] != max) {
	            secmax = arr[i];
	        }
	    }

	    System.out.println("Maximum: " + max);
	    System.out.println("Second Maximum: " + secmax);
	}

}
