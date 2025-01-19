package com.MyThread.Durga;

class MyThread2 extends Thread{
	public void start() {
		super.start();
		System.out.println("Start method");
	}
	public void run() {
		System.out.println("run");
	}
}

public class Test {

	public static void main(String[] args) {
		MyThread2 mt=new MyThread2();
		mt.start();
		System.out.println("Main Method");
		

	}

}
