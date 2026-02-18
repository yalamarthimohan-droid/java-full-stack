package com.arrays;

public class AddTwoArrays {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] a = { 6,7,8,9,10,11 };
		int[] b = { 5, 4, 3 };
		int[] c = new int[a.length];

		for (int i = 0; i < a.length; i++) {
			if(i<a.length && i< b.length) {
				c[i] = a[i] + b[i];
			}     
			else if(i<a.length) {
				c[i]=a[i];
			}
			else {
				c[i]=b[i];
			}

		}
		
		for (int i = 0; i < c.length; i++) {
			System.out.println(c[i]);
		}

	}

}
