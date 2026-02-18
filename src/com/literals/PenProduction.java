package com.literals;
import java.math.*;
public class PenProduction {
	BigDecimal PC;
	BigDecimal RM= new BigDecimal("18000");
	BigDecimal LC= new BigDecimal("12000");
	BigDecimal FO= new BigDecimal("6000");
	BigDecimal WM= new BigDecimal("0.05");
	BigDecimal SM= new BigDecimal("0.02");
	BigDecimal AC= new BigDecimal("3500");
	BigDecimal TP= new BigDecimal("2000"); 
	{
		WM=RM.multiply(WM);
		System.out.println("wast Meterial:"+WM);
		SM=RM.multiply(SM);
		System.out.println("scrap meterial:"+SM);
		WM=WM.subtract(SM);
		System.out.println("wast meterial after:"+WM);
		RM = RM.subtract(WM);
		System.out.println("Raw Meterial:"+RM);
		PC=RM.add(LC).add(FO).add(AC);
		System.out.println("total production cost:"+PC);
		PC=PC.divide(TP);
		System.out.println("cost per pen:"+PC);
		}
	public static void main(String[] args) {
		PenProduction P = new PenProduction();
		}
}
