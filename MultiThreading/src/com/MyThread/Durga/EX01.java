package com.MyThread.Durga;

public class EX01 {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		MyThread t=new MyThread();
		System.out.println(t.getName());
		Thread.currentThread().setName("Pawan Kalyanm");
		System.out.println(Thread.currentThread().getName());
		

	}

}
