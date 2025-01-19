package thread;

class A{
	public synchronized void d1(B b) {
		System.out.println("Thread1 Start Execution of d1()");
		
		try {
			
			Thread.sleep(6000);
		} catch (Exception e) {
			System.out.println("Thread1 trying to call B's last()");
			b.last();
		}
	}
		public synchronized void last() {
			System.out.println("inside A,This last Method()");
		}
	
}
//----------------------------------------------------------------------------
class B{
	public synchronized void d2(A a) {
		System.out.println("Thread2 start Execution of d2()");
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			System.out.println("Thread2 trying to call A's last()");
			a.last();
		}
	}
	public synchronized void last() {
		System.out.println("inside B,this is last method()");
	}
}
//------------------------------------------------------------------------
public class ThreadTest extends Thread{
	A a=new A();
	B b=new B();
	
	public void m1() {
		this.start();
		a.d1(b);
	}
	
    public void run() {
    	
    	b.d2(a);
    }
	
	public static void main(String[] args){
		ThreadTest t1=new ThreadTest();;
		t1.m1();
	}

}



