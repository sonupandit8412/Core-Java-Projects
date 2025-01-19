package com.MyThread.Durga;

class A{
	public synchronized void d1(B b) {
		System.out.println("Thread Start execution of d1");
		try {
			Thread.sleep(6000);
		}
		catch(InterruptedException e) {
			System.out.println("Thread 1 trying to call B's last()");
			b.last();
		}
	}
		public synchronized void last() {
			System.out.println("inside  A, this is last() method");
		}
}
class B{
	public synchronized void d2(A a) {
		System.out.println("Tread 2 start execution of d2() method");
	try {
		Thread.sleep(6000);;
	}
	catch(InterruptedException e) {
		System.out.println("Thread Trying to call A's last() method");
		a.last();
	}
	}
	public synchronized void last() {
		System.out.println("inside B,this is last() Method");
	}
	}

public class DeadLock extends Thread {

	public static void main(String[] args) {
		A a=new A();
		B b=new B();
	}
//		public void m1() {
//			this.start();
//			a.d1(b);//this line extends by main thread
//		}
//		public void run() {
//			b.d2(a);//this line exrecuted by child thread
//		}
	
		public static void main1(String[]args) {
			DeadLock d=new DeadLock();
			//d.m1();
		}
}
