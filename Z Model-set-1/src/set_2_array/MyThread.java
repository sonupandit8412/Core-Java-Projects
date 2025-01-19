package set_2_array;

class Example implements Runnable{

	@Override
	public void run() {
		
			for(int i=0;i<=10; i++) {
				System.out.println("Child thread");
			}
		}
}

 
public class MyThread {
	

    public static void main(String[] args) {
	
	Example ex=new Example();
	Thread th=new Thread(ex);
	th.start();
	
		for(int i=0;i<=10; i++) {
			System.out.println("Main Thread");
		}
	}
}
