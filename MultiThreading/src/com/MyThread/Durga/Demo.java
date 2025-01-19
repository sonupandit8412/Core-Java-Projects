package com.MyThread.Durga;

class MyThread3 extends Thread{
	public  void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Virat");
			
			try {
				Thread.sleep(2000);
			}
			catch(InterruptedException e) {}
				System.out.println("Kohli");
		}
	}
}
public class Demo {

	public static void main(String[] args) {
		MyThread3 mt=new MyThread3();
		mt.start();
		
		for(int i=0; i<10; i++) {
			System.out.println("YouRaj");
		}
	}
}
