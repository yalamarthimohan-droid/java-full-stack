package com.javalab;
import java.math.BigInteger;

public class Integer {
	static BigInteger bi1;
	static BigInteger bi2;
	static void mohan(){
		bi1= new BigInteger("9989537327");
		bi2=new BigInteger("9989537327");
	}
	

	public static void main(String[] args) {
		Integer i = new Integer();
		mohan();
		
		System.out.println(i.bi1.add(i.bi2));
		System.out.println(i.bi1.subtract(i.bi2));
		System.out.println(i.bi1.divide(i.bi2));
		System.out.println(i.bi1.multiply(i.bi2));

	}

}
