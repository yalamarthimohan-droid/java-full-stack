package com.casestudy;

public class Employee {
	float salary=10000;
	float FA=0.12F;
	float IA=0.03F;
	float ID=0.02F;
	float Total;
	float NET;
	
	static void worker(Employee E) {
		System.out.println("salary:"+E.salary);
		E.FA=E .salary*E.FA;
		System.out.println("field allowence:"+E.FA);
		E.IA=E.salary*E.IA;
		System.out.println("Internet Alloence:"+E.IA);
		E.Total=E.salary+E.FA+E.IA;
		System.out.println("total salary:"+E.Total);
	}
	void mohan() {
		ID=salary*ID;
		System.out.println("Insurence dedection:"+ID);
		
	}
	void moh() {
		Total=Total-ID;
		System.out.println("monthly income:"+Total);
		NET=Total*12;
		System.out.println("NET salary:"+NET);
		
		
	}
	

	public static void main(String[] args) {
		Employee E = new Employee();
		worker(E);
		E.mohan();
		E.moh();

	}

}
