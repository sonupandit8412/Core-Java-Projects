package com.MyThread.Durga;

class MyRunnable01 implements Runnable{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Child thread");
		}
	}
}

public class OverridMyThread {

	public static void main(String[] args) {
		MyRunnable01 r=new MyRunnable01();
		Thread t1=new Thread(r);
		Thread t2=new Thread(r);
		//t1.start();
		//System.out.println("----------------");
		//t2.start();
		//t1.run();
		//t2.run();
		r.run();
		
		
		for(int i=1; i<10; i++) {
			System.out.println("Main Thread");
		}

	}

}
