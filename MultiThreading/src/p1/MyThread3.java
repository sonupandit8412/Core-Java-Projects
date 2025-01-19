package p1;

public class MyThread3 extends Thread{

	public void run() {
		System.out.println("Run");
	}
	public static void main(String[] args) {
		System.out.println("main");
		Thread mt=new Thread();
		
		mt.start();
		//mt.start();

	}

}
