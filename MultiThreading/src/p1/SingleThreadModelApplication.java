package p1;

class PrintNumbers{
	//task1
	 void print1To50(){
		for(int i=1; i<=50; i++) {
			System.out.println(i+"\t");
			try {
				Thread.sleep(100);
			}
			catch(InterruptedException ie){
				ie.printStackTrace();
			}
		}
	}
	 void print50To1() {
		 for(int i=50; i>=1; i--) {
			 System.out.println(i+"\t");
			 
			 try {
				 Thread.sleep(100);
			 }
			 catch(InterruptedException ie) {
				 ie.printStackTrace();
			 }
		 }
	 }
}


public class SingleThreadModelApplication {

	public static void main(String[] args) {
		PrintNumbers pn=new PrintNumbers();
        
		long time1=System.currentTimeMillis();
		
		pn.print1To50();
		System.out.println();
		
		pn.print50To1();
		long time2=System.currentTimeMillis();
		System.out.println("Tine take to complite both task:"+((time2-time1)/1000)+"secs");
	}

}
















