package com.MyThread.Durga;

class MyThread77 extends Thread{
	public void run() {
		for(int i=0; i<=10000; i++) {
			System.out.println("I am lazy Thread- "+i);
		}
		System.out.println("I am existing into sleeping state");
		try {
			Thread.sleep(10000);
		}
		catch(InterruptedException e) {
			System.out.println("I got TempThread");
		}
	}
}

public class ThreadSleepDemo2 {

	public static void main(String[] args) {
		MyThread77 t=new MyThread77();
		t.start();
		t.interrupt();

	}

}
