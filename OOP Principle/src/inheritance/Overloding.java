package inheritance;

public class Overloding {
  
	public void m1(int i,float f) {
		System.out.println("int-float version");
	}
	public void m1(float f,int i) {
		System.out.println("float-int version");
	}
	
	public static void main(String[] args) {
		 Overloding o=new Overloding();
		 o.m1(10,10.5f);
		 o.m1(5f,10);
       //  o.m1(10, 10);
       //  o.m1(10.5f,10.5f);
	}

}
