package com.MyThread.Durga;

class MyThread44 extends Thread{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Seeta Thread");
			
			try {
				Thread.sleep(2000);
			}
			catch(InterruptedException e) {
				
			}
		}
	}
}


public class ThreadJoinDemo {

	public static void main(String[] args)throws InterruptedException {
		MyThread44 t=new MyThread44();
		t.start();
		t.join();
		
		for(int i=0; i<10; i++) {
			System.out.println("Rama Thread");
		}

	}

}
