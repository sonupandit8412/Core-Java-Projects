package thread;

class MyThread2 extends Thread{
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Child Thread");
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class DemonThread {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().isDaemon());
		//Thread.currentThread().setDaemon(true);
		MyThread2 t=new MyThread2();
		t.setDaemon(true);
		System.out.println(t.isDaemon());
		t.start();
		System.out.println("end of main thread");

	}

}
