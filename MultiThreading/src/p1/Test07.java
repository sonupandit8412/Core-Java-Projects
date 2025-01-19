package p1;

class MyThread07 extends Thread{
	public void run() {
		for(int i=1; i<=20; i++) {
			System.out.println(this.getName()+"run: "+i);
		}
	}
}
public class Test07 {

	public static void main(String[] args) {
		MyThread07 mt1=new MyThread07();
		mt1.start();
		
		//mt1.start();
		MyThread07 mt2=new MyThread07();
		mt2.start();
		
		MyThread07 mt3=new MyThread07();
		mt3.start();

	}

}
