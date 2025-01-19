package thread;

class ThreadA extends Thread{
	public void run() {
		System.out.println("Thread 'A' Execute");
	}
}

class ThreadB extends Thread{
	public void run() {
		System.out.println("Thread 'B'Execute");
	}
}

class ThreadC extends Thread{
	public void run() {
		System.out.println("Thread 'C' Execute");
	}
}

class ThreadD extends Thread{
	public void run() {
		System.out.println("Thread 'D' Executed");
	}
}

class ThreadE extends Thread{
	public void run() {
		System.out.println("Thread 'E' Excuted");
	}
}

public class Demo {

	public static void main(String[] args) {
		System.out.println("Main Thread Start");
		ThreadA a=new ThreadA();
		a.start();
		ThreadB b=new ThreadB();
		b.start();
		ThreadC c=new ThreadC();
		c.start();
		ThreadD d=new ThreadD();
		d.start();
		ThreadE e=new ThreadE();
		e.start();
		System.out.println("Main Thread End");
		
	}

}




















