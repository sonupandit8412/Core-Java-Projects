package com.MyThread.Durga;

class MyThread11 extends Thread{
	
}

public class TestPriority {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getPriority());//5
		//Thread.currentThread().setPriority(15);
		Thread.currentThread().setPriority(7);
		System.out.println(Thread.currentThread().getPriority());
		MyThread11 t=new MyThread11();
		System.out.println(t.getPriority());

	}

}
