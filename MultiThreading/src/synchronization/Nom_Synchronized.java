package synchronization;

class Display2{
	public void displayN() {
		for(int i=1; i<=10; i++) {
			System.out.println(i);
			try {
				Thread.sleep(2000);
			}
			catch(InterruptedException e) {
			}
		}
	}
	public void displayC() {
		for(int i=65; i<=75; i++) {
			System.out.println((char)i);
			try {
				Thread.sleep(2000);
			}
			catch(InterruptedException e){
			}
		}
	}
}
//------------------------------------------------
class MyThread3 extends Thread{
	Display1 d;
	MyThread3(Display1 d){
		this.d=d;
	}
	public void run() {
		d.displayN();
	}
}
//-----------------------------------------------
class MyThread4 extends Thread{
	Display1 d;
	MyThread4(Display1 d){
		this.d=d;
	}
	public void run() {
		d.displayC();
	}
}
//------------------------------------------------
public class Nom_Synchronized {

	public static void main(String[] args) {
		Display1 d=new Display1();
		MyThread3 t1=new MyThread3(d);
		MyThread4 t2=new MyThread4(d);
		t1.start();
		t2.start();
	}

}
