package com.pattrans;

public class RectanglePattern {

	public static void main(String[] args) {
		System.out.println("main method started");
		int n=5;
		for(int i=0;i<n-1;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("*  ");
			}
			System.out.println();
		}
	}

}
