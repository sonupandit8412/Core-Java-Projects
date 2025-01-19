package com.MyThread.Durga;

class MyThread33 extends Thread{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Child Thread");
			Thread.yield();
		}
	}
}
public class ThreadYield {

	public static void main(String[] args) {
		MyThread33 mt=new MyThread33();
		mt.start();
	  for(int i=0; i<10; i++) {
		  System.out.println("Main Thread");
	  }
   }
}
