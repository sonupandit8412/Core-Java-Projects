package set_2_array;

public class DemoThread extends Thread{
	
	public  void run() {
		for(int i=0;i<=10; i++) {
			System.out.println("Child thread");
		}
	}

	public static void main(String[] args) {
		//System.out.println("Main thread");
          DemoThread td=new DemoThread();
          td.start();
          
      		for(int i=0;i<=10; i++) {
      			System.out.println("Main thread");
      	}
	}
}  
