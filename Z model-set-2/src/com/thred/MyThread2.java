package com.thred;

public class MyThread2 implements Runnable{

	@Override
	public void run() {
		for(int i=0; i<=10; i++)
			System.out.println("Child thread");		
	}
	
	public static void main(String[] args) {
		
		
		MyThread2 mt=new MyThread2();
		Thread th=new Thread(mt);
		th.start();
		for(int i=0; i<=10; i++)
			System.out.println("Main thread");
	}

}
