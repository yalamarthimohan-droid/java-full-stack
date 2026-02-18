package com.mohanjavaproject1;

public class Test {
	{
		System.out.println("instance");
	}
	static
	{
		System.out.println("static");
	}

	public static void main(String[] args) {
		new Test();

	}

}
