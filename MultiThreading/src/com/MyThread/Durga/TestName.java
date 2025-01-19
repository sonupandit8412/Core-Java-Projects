package com.MyThread.Durga;

class MyThread01 extends Thread{
	public void run() {
		System.out.println("run() executed by thread: "+Thread.currentThread().getName());
	}
}


public class TestName {

	public static void main(String[] args) {
		MyThread01 t=new MyThread01();
		t.start();
		System.out.println("Main method executed by thread: "+Thread.currentThread().getName());
        Thread.currentThread().setName("SKP");
        System.out.println("Main method executed by thread: "+Thread.currentThread().getName());
	}

}
