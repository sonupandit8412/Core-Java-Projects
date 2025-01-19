package static_Inner_Class1;

public class Demo3 {
   int x=10;
   
   static class A{
	   static void m1() {
		  // A a=new A();
		  //System.out.println(a.x);
	  
		  Demo3 e=new Demo3(); 
		  System.out.println(e.x);
	   }
   }
  
}
