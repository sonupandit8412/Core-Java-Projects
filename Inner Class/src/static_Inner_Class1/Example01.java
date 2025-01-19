package static_Inner_Class1;

class Ex {
      static class A{
    	  static int x=10;
    	  int y=20;
    	  private int z=30;
      }
}

public class Example01{
	public static void main(String[]args) {
		System.out.println("x: "+Ex.A.x);
		
		Ex.A a=new Ex.A();
		System.out.println("y: "+a.y);
		//System.out.println("x: "+a.z);
	}
}