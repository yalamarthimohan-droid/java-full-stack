package com.pattrans;

public class InvertedRgAngTriangle {

	public static void main(String[] args) {
		System.out.println("main method started");
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
