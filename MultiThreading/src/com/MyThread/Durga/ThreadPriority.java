package com.MyThread.Durga;

class MyThread22 extends Thread{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Child Thread");
		}
	}
}


public class ThreadPriority {

	public static void main(String[] args) {
		MyThread22 t=new MyThread22();
		t.setPriority(10);
		t.start();
		System.out.println("Name: "+Thread.currentThread().getName());
		
		for(int i=0; i<10; i++) {
			System.out.println("Main Thread");
		}

	}

}
