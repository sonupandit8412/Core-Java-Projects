package com.MyThread.Durga;

class Mythread1 extends Thread{
	public void run() {
		System.out.println("no-arg method");
	}
	public void run(int i) {
		System.out.println("int-arg method");
	}
}

public class MTdemo {

	public static void main(String[] args) {
		Mythread1 mt=new Mythread1();
		mt.start();
		mt.run(10);
	}

}
