package com.nit.thread;

class Table{
	void printTable(int n) {
		
		synchronized (this) {
			for(int i=0; i<10; i++) {
				System.out.println("Chaild thread");
			}
			
			try {
				Thread.sleep(4000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

class MyThread1 extends Thread{
	Table t;
	
	MyThread1(Table t){
		this.t=t;
	}
	
	public void run() {
		t.printTable(5);
	}
}


class MyThread2 extends Thread{
	Table t;
	
	MyThread2(Table t){
		this.t=t;
	}
	
	public void run() {
		t.printTable(1000);
	}
}

public class TestSynchronizedBlock {

	public static void main(String[] args) {

		Table obj=new Table();
		MyThread1 t1=new MyThread1(obj);
		MyThread2 t2=new MyThread2(obj);
		
		t1.start();
		System.out.println("-----Main Thread-------");
		t2.start();
        
	}

}
