package com.MyThread.Durga;

class MyThread99 extends Thread{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Child Thread");
			
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		}
	}
}

public class DaemonThreadDemo {

	public static void main(String[] args) {
		MyThread99 t=new MyThread99();
		System.out.println(t.isDaemon());
		t.setDaemon(true);
		System.out.println(t.isDaemon());
		t.start();
		System.out.println("end of Main Method");

	}

}
