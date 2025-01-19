package com.MyThread.Durga;

class MyThread02 extends Thread{
	public void run() {
		System.out.println("Run method executed by thread"+
	Thread.currentThread().getName());
	}
}


public class EX02 {

	public static void main(String[] args) {
		MyThread02 t=new MyThread02();
		t.start();

		System.out.println("Main Method executed by Thread:"+
		Thread.currentThread().getName());
	}

}
