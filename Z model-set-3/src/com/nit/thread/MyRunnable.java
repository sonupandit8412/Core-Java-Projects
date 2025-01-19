package com.nit.thread;

class Example1 implements Runnable{

	@Override
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Chaild thread");
//			Thread.yield();
		}
		
	}
	
}

public class MyRunnable {

	public static void main(String[] args) {
		System.out.println("Main Thread");
		
		Example1 ex=new Example1();
		Thread th=new Thread(ex);
		th.start();
		
		for(int i=0; i<10; i++) {
			System.out.println("Parent Thread");
//			Thread.yield();
		}

	}

}
