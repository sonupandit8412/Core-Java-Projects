package static_non_Static_Excution_OOP;

class Example{
	int x=m1();
	int m1() {
	   System.out.println("EX NSV");
	   return 10;
	}
	{
		System.out.println("EX NSB");
	}
	Example(){
		System.out.println("EX NSC");
	}
	void m2() {
		System.out.println("SA NSV");
	}
}

public class Sample extends Example {

	int y=m3();
	  int m3() {
		  System.out.println("SA NSV");
		  return 20;
	  }
	  {
		  System.out.println("SA NSB");
	  }
	  Sample(){
		  System.out.println("SA NPC");
	  }
	  void m4() {
		  System.out.println("SA NSM");
	  }
	  
	public static void main(String[] args) {
		Sample s=new Sample();
        s.m4();
       
	}
}
