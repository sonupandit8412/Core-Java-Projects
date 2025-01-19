package practice;

public class MyRannable implements Runnable {
int count=0;
	@Override
	public void run() {
		for(int i=1; i<=10; i++) {
			System.out.println("Child Thtread -> "+count++);
		}
		
	}
	public static void main(String[] args) {
		MyRannable mr=new MyRannable();
		Thread th=new Thread(mr);
		th.start();
        int count=0;
        
		for(int i=1; i<=10; i++) {
			System.out.println("Main Thtread -> "+count++);
		}
		
	}

	

}
