package com.literals;
import java.math.*;
public class Company {
	static BigDecimal salary=new BigDecimal("5000");
	BigDecimal DA =new BigDecimal("0.08");
	BigDecimal PF=new BigDecimal("0.03");
	BigDecimal GST=new BigDecimal("0.07");
	BigDecimal NETannual= new BigDecimal("12");
	{
		System.out.println(salary);
//		DA=salary.multiply(DA);
//		System.out.println(DA);
//		DA=salary.add(DA);
//		System.out.println(DA);
		PF=salary.multiply(PF);
		System.out.println(PF);
		PF=salary.subtract(PF);
		System.out.println(PF);
		GST=PF.multiply(GST);
		System.out.println(GST);
		GST=PF.subtract(GST);
		System.out.println(GST);
		NETannual=GST.multiply(NETannual);
		System.out.println(NETannual);
		
		
	}
	
	
	

	public static void main(String[] args) {
		Company c = new Company();
	}

}
