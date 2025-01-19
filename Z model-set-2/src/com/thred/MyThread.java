package com.thred;

public class MyThread extends Thread{
	
	
	public void run() {
		for(int i=0; i<=10; i++)
		System.out.println("Child thread");
		Thread.yield();
	}

	public static void main(String[] args) {
		MyThread th=new MyThread();
		th.start();
		for(int i=0; i<=10; i++)
			System.out.println("Main thread");
	}
}
