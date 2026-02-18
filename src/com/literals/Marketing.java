package com.literals;

public class Marketing {
	static double salary=10000;
	double TL=0.12;
	double in=0.03;
	double insur=0.02;
	double total;
	static void mohan(Marketing M ) {
//		Marketing M = new Marketing();
		M.TL=salary*M.TL;
		System.out.println(M.TL);
		M.in=salary*M.in;
		System.out.println(M.in);
		M.total=salary+M.TL+M.in;
		System.out.println(M.total);	    	
		
		
	}
	void siva() {
//		mohan(this);
//		Marketing M1 = new Marketing();
		insur=(salary*insur);
		System.out.println(insur);
		
		
	}
	void salary() {
		
		total=total-insur;
		System.out.println(total);
	}
	
	
	
	public static void main(String[] args) {
		Marketing M3 = new Marketing();
		mohan(M3);
		M3.siva();
		M3.salary();
		
		

	}

}
