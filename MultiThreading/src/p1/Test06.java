package p1;

class MyRunnable06 implements Runnable{
	public void run() {
		for(int i=50; i<=100; i++) {
			if(i%2!=0) {
				System.out.println("run: "+i);
			}
		}
	}
}

public class Test06 {

	public static void main(String[] args) {
		MyRunnable06 mr=new MyRunnable06();
		Thread th=new Thread(mr);
		th.start();
		
		for(int i=1; i<=50; i++) {
			if (i%2==0)
				System.out.println("main: "+i);
		}

	}

}
