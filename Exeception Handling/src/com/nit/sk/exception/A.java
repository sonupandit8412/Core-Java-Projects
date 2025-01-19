package com.nit.sk.exception;

//import javax.print.PrintException;
/*
public class A {
	void m1() {
		}
}
class B extends A{
	void m1() {
	}
}
class C extends A{
	void m1() throws RuntimeException {
	}
}
class D extends A{
	void m1()//throws Exception
	{
	}
}
*/
class A{
	void m1()throws InterruptedException{
	}
}
class B extends A{
	void m1()throws InterruptedException{	
	}
}
class c extends A{
	void m1(){
	}
}
class D extends A{
	//void m1() throws Exception
	{
	}
}
class E extends A{
	void m1() {
		//super.m1();
	}
}
class F{
	static void m2()throws ClassNotFoundException{
	}
}/*
class G extends A{
	void m1()throws ClassNotFoundException{
		F.m2();
	}
}
*/
class G extends A{
	void m1() {
		try {
			F.m2();
		}
		catch(ClassNotFoundException e) {
			//throw new RunimeException();
		}
	}
}








