package com.MyThread.Durga;

class MyThread extends Thread{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Child Thread");
		}
	}
	
}

public class ThreadDemo {

	public static void main(String[] args) {
       MyThread mt=new MyThread();
       
       mt.run();
       
       for(int i=0; i<10; i++) {
			System.out.println("main thread");
		}
       

	}

}
