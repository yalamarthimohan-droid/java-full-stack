package com.mohanjavaproject1;

public class worker {
	worker w;
	
	int wid;
	String wname;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalized");
	}
	void student() {
		System.out.println("student");
	    worker s1 =new worker();
	    worker s2= new worker();
	       }
	public static void main(String[] args) {
		worker w1 = new worker();
		worker w2 = new worker();
		worker w3 = new worker();
		
//    	w1=null;
//	    w2=null;
		w3=null;
	    w1.w=w2;
	    w2.w=w1;
	    w1=w3;
	    System.out.println(w1);
	    System.out.println(w1);
	    System.out.println(w2);
	    System.out.println(w3);
		System.gc();
	}

}
