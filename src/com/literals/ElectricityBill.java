package com.literals;

public class ElectricityBill {
	double units= 120;
	double rpu= 6;
	static double gst = 0.05;
	double basicbill;
	static double withgst;
	double total;
	void bill() {
		basicbill= units*rpu;
		System.out.println(basicbill);
	}
	static void Total(ElectricityBill E) {
		
		withgst=E.basicbill*gst;
		System.out.println(withgst);
		E.total=withgst+E.basicbill;
		System.out.println(E.total);
		
		
	}

	public static void main(String[] args) {
		ElectricityBill E = new ElectricityBill();
		E.bill();
		Total(E);

	}

}
