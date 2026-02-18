package com.javalab;
import java.math.BigDecimal;

public class Decimal {
	BigDecimal bd1= new BigDecimal("11234569");
	BigDecimal bd2= new BigDecimal("11234569");
	public static void main(String[] args) {
		Decimal b = new Decimal();
		
		System.out.println(b.bd1.add(b.bd2));
		System.out.println(b.bd1.multiply(b.bd2));
		System.out.println(b.bd1.divide(b.bd2));
		System.out.println(b.bd1.subtract(b.bd2));

	
	
	}

}
