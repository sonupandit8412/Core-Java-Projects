package com.MyThread.Durga;

class MyThread55 extends Thread{
	static Thread mt;
	public void run() {
		try {
			mt.join();
		}
		catch(InterruptedException e) {
		}
		for(int i=0; i<10; i++) {
			System.out.println("Child Thread");
		}
	}
}
public class ThreadJoinDemo1 {

	public static void main(String[] args) throws InterruptedException {
		MyThread55.mt=Thread.currentThread();
		MyThread55 t=new MyThread55();
		t.start();
		
		for(int i=0; i<10; i++) {
			System.out.println("Main Thread");
			Thread.sleep(2000);
		}
	}

}
