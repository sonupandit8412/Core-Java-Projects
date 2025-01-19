package com.MyThread.Durga;

class MyThread66 extends Thread{
	public void run() {
		try {
			for(int i=0; i<10; i++) {
				System.out.println("i am lazy Thread"+i);
				Thread.sleep(2000);
			}
		}
		catch(InterruptedException e) {
			System.out.println("I got Interruped");	
		}
	}
}

public class ThreadSleepDemo {

	public static void main(String[] args) {
		MyThread66 t=new MyThread66();
		t.start();
		
		//t.interrupt();
		System.out.println("End of main Thread");

	}

}
