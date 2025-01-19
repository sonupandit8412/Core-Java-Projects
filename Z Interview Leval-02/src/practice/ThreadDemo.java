package practice;

public class ThreadDemo extends Thread {
     int count=0;
	public synchronized void wish() {
		for(int i=1; i<=10; i++) {
			System.out.println("Child Thtread -> "+count++);
		}
	}

	
	public static void main(String[] args) {
		ThreadDemo td=new ThreadDemo();
		td.wish();
	int count=0;
			for(int i=1; i<=10; i++) {
				System.out.println("Main Thtread -> "+count++);
			}

	}

}
