package synchronization;

class Display11{
	public void wish(String name) {
		;;;;;;;;//1 lakh line
		synchronized(this) {
			for(int i=0; i<10; i++) {
				System.out.println("Good morning");
				
				try {
					Thread.sleep(2000);
				}
				catch(InterruptedException e) {
				}
				System.out.println(name);
			}
		}
		;;;;;;;;;;;;;;;;//1 lakh line code
	}
}

class MyThread11 extends Thread{
	Display11 d;
	String name;
	
	MyThread11(Display11 d,String name){
		this.d=d;
		this.name=name;
	}
	public void run() {
		d.wish(name);
	}
}

public class SynchronizedDemoNew {

	public static void main(String[] args) {
		Display11 d=new Display11();
		MyThread11 t1=new MyThread11(d,"Dhoni");
		MyThread11 t2=new MyThread11(d,"YouRaj");
		t1.start();
		t2.start();
	}
}












