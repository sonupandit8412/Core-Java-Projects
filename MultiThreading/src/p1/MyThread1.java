package p1;

public class MyThread1 extends Thread{

	public void run() {
		for(int i=1; i<=50; i++) {
			System.out.println("run: "+i);
		}
	}
	public static void main(String[] args) {
		MyThread1 mt=new MyThread1();
		//mt.start();
		mt.run();
		
		for(int i=1; i<=50; i++) {
			System.out.println("main: "+i);
		}

	}

}
