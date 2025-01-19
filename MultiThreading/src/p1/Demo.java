package p1;

class MyThread extends Thread{
	public void run() {
		System.out.println("Run");
	}
}

public class Demo {

	public static void main(String[] args) {
		System.out.println("Main");
		MyThread mt=new MyThread();
		mt.start();
        System.out.println("End");
	}

}
