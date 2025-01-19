package com.MyThread.Durga;

class Display{
	public void d1() {
		for(int i=1; i<=10; i++) {
			System.out.println(i);
			try {
				Thread.sleep(2000);
			}
			catch(InterruptedException e) {}
		}
	}
	public void d2() {
		for(int i=65; i<=75; i++) {
			
		}
	}
}




public class TestDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
