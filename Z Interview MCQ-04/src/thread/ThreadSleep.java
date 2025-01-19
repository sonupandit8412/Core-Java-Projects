package thread;

class SynDemo implements Runnable{
	public synchronized void run() {
		OpenFile();
	}
	private synchronized void OpenFile() {
		for(int i=0; i<=5; i++) {
			System.out.println("1st Runnable Thread "+i+" Times ");
			
		}
	}	
}


public class ThreadSleep {

	public static void main(String[] args) {
	  SynDemo s=new SynDemo();
	  Thread t=new Thread(s);
	  
	  t.start();
	  for(int i=0; i<=5; i++) {
			System.out.println("Main Runnable Thread "+i+" Times ");
			
		}
		
	}

}





















