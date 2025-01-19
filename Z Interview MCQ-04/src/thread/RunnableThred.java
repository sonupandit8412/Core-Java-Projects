package thread;

class MyRunnable1 implements Runnable{
	public void run() {
		for(int i=0; i<=5; i++) {
			System.out.println("1st Runnable Thread "+i+" Times ");
			
		}System.out.println("End of thread 1");
	}
}

class MyRunnable2 implements Runnable{
	public void run() {
		for(int i=5; i>=0; i--) {
			System.out.println("2st Runnable Thread "+i+" Times ");
			
		}System.out.println("End of thread 2");
	}
}



public class RunnableThred {

	public static void main(String[] args) {
		MyRunnable1 r1=new MyRunnable1();
		Thread t1=new Thread(r1);
		t1.start();
		
		MyRunnable2 r2=new MyRunnable2();
		Thread t2=new Thread(r2);
		t2.start();

	}

}
