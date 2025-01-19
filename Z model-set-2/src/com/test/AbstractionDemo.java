package com.test;

interface A{  
//	 int x=10;
	
void a();  
void b();  
void c();  
void d();  

private void m1() {
	System.out.println("Private Method");
}
}  
  
abstract class B implements A{  
public void c(){System.out.println("I am c");}  

}  
  
class M extends B{  
public void a(){System.out.println("I am a");}  
public void b(){System.out.println("I am b");} 
//public void c(){System.out.println("I am c1");}
public void d(){System.out.println("I am d");}  



}  


public class AbstractionDemo{

	public static void main(String[] args) {
		
		A a=new M();
		a.a();
		a.b();
		a.c();
		a.d();
		

	
	}
}
