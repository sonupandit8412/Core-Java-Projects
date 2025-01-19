package p1;

class AddThread extends Thread{
	int sum=0;
	public void run() {
		for(int i=0; i<=50; i++) {
			sum+=i;
			System.out.println("The Addition: "+getName()+sum);
		}
	}
}

class SubThread extends Thread{
	int diff=0;
	public void run() {
		for(int i=50; i>=0; i--) {
			diff -=i;
			System.out.println("The Substraction: "+getName()+diff);
		}
	}
}

public class MultiThreadingWithDiffrentLogic {

	public static void main(String[] args) {
		System.out.println("main start");
		AddThread add=new AddThread();
		add.start();
		
		SubThread sub=new SubThread();
		sub.start();
		System.out.println("main exited");

	}

}
