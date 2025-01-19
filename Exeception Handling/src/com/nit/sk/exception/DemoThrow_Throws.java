package com.nit.sk.exception;

public class DemoThrow_Throws {
	
	static void m1() {
		try{
			throw new InterruptedException();
		}
		 catch(InterruptedException e){
			 System.out.println(e);
		}
	
	}
	
	public static void main(String[]args) {
		
		System.out.println("Main start");
		DemoThrow_Throws d=new DemoThrow_Throws();
		//System.out.println(d.m1());
		d.m1();
	}

}
