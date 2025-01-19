package p1;

class MyThread09 extends Thread{
	int x;
	MyThread09(){
		x=5;
	}
	MyThread09(int x){
		this.x=x;
	}
	public void run() {
		for(int i=0; i<this.x; i++) {
			System.out.println(getName()+"Run: "+i);
		}
	}
	
}
public class MultipleThreadWithSameLogic {

	public static void main(String[] args) {
		MyThread09 mt1=new MyThread09();
		mt1.start();
		
		MyThread09 mt2=new MyThread09(10);
		mt2.start();
		
		MyThread09 mt3=new MyThread09(20);
		mt3.start();
		
		for(int i=0; i<20; i++) {
			System.out.println("main: "+i);
		}

	}
}









