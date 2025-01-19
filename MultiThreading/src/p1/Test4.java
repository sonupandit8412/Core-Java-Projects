package p1;
//Devlop a program to execute to task concurrently
//1)display 1-20 and
//2)display 20-10 concurently from two diffrent thread
class MyThread2 extends Thread{
		public void run() {
			for(int i=20; i>=1; i--) {
				System.out.println("run: "+i);
			}
		}
	}

public class Test4 {
	public static void main(String[] args) {
		MyThread3 mt=new MyThread3();
		mt.start();
    //task #1
		for(int i=1; i<=20; i++) {
			System.out.println("main: "+i);
		}
	}

}
