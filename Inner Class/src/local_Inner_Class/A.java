package local_Inner_Class;



public class A {
    
	static int a=10;
	int b=10;
	
	static void m1() {
		final int c=10;
		int d=10;
		
		class B{
		     void m1(final int e,int f) {
		    	 System.out.println(a);
		    	// System.out.println(b);
		    	 System.out.println(c);
		    	 System.out.println(d);
		    	 System.out.println(e);
		    	 System.out.println(f);
		    	 
		     }
		     
		}//end class b
	}
	void m2() {
		class C{
			void m2() {
				System.out.println(a);
				System.out.println(b);
			}
		}
	}
	public static void main(String[]args) {
		A a1=new A();
		a1.a=5;
		a1.b=6;
		a1.m1();
		a1.m2();
		
		
		A a2=new A();
		a2.a=7;
		a2.b=8;
		a2.m1();
		a2.m2();
		
		
		
	}
}















