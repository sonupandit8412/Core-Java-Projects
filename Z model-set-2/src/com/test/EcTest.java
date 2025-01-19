package com.test;

class Act{
	static int x=11;
	int a=10;
	
	public void m1() {
		System.out.println("M1 method executed");
	}
}


public class EcTest extends Act{

	int a=20;
    static int x=21;
    
    public void m1() {
    	System.out.println("Child m1() executed");
    }
	public static void main(String[] args) {
		Act a1=new Act();
		Act a2=new EcTest();
		EcTest e1=new EcTest();
//		EcTest e2=(EcTest) new Act();
		
		System.out.println(a1.a);
		System.out.println(a1.x);
		a1.m1();
		
		System.out.println();
		System.out.println(a2.a);
		System.out.println(a2.x);
		a2.m1();
		
		System.out.println();
		System.out.println(e1.a);
		System.out.println(e1.x);
		e1.m1();
		
		
	}

}


















