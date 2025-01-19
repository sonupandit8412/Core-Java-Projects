package com.nit.thread;

class Example extends Thread{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Chaild thread");
//			Thread.yield();
		}
	}
}

public class MyThread{
	
	public static void main(String[] args) {
		System.out.println("Main Thread");
		
		for(int i=0; i<10; i++) {
			System.out.println("Parent Thread");
		}
		
		Example th=new Example();
		th.start();
	}
}
