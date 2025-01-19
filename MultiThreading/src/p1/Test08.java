package p1;

class MyThread08 extends Thread{
	private int x;
	
	MyThread08(int x){
		this.x=x;
	}	
		public void run() {
			for(int i=1; i<=x; i++) {
				System.out.println(getName()+"run: "+i);
		}
	}
}
public class Test08 {
	public static void main(String[] args) {
		MyThread08 mt1=new MyThread08(10);
		mt1.start();
		
		MyThread08 mt2=new MyThread08(10);
		mt2.start();
	}
}



















