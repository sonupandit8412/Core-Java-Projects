package com.MyThread.Durga;

public class DemoJoin {

	public static void main(String[] args)throws InterruptedException {
		Thread.currentThread().join();
		System.out.println("Main");

	}

}
