package p1;
//Devlop a program to perform two tasks concurrently from 
//to thread 
//1)displey all even number from 1-50
//2)display all odd number from 50-100;
//creating custom thread by emplimenting
class Myrunnable5 implements Runnable{

	@Override
	public void run() {
		for(int i=50; i<=100; i++) {
			if(i%2!=0)
				System.out.println("run: "+i);
		}
	}
}

public class Test5 {

	public static void main(String[] args) {
		Myrunnable5 mr=new Myrunnable5();
		Thread th=new Thread(mr);
		th.start();
      for(int i=1; i<=50; i++) {
    	  if(i%2==0) {
    		  System.out.println("main: "+i);
    	  }
      }
	}
}
