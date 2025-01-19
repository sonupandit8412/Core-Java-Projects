package p1;

public class C {
     private C() {
    	 System.out.println("C no arg constructor");
     }
     public C(String s) {
    	 System.out.println("C string constructor");
     }
     public void m1() {
    	 System.out.println("C m1");
     }
}
