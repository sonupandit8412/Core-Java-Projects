package com.MyThread.Durga;

class MyThread88 extends Thread{
	
}

public class TestDemon {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().isDaemon());//false
		//Thread.currentThread().setDaemon(true);
		MyThread88 t=new MyThread88();
		System.out.println(t.isDaemon());//false
		t.setDaemon(true);
		System.out.println(t.isDaemon());//true

	}

}
