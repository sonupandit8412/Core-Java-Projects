package inheritance;
  
class P{
	public void m1() {
		System.out.println("parrent");
	}
}
class C extends P{
	public void m2() {
		System.out.println("child");
	}
}

public class Demo_IS_A_Relation {
	public static void main(String[]args) {
     P p=new P();
     p.m1();
    // p.m2();   //p class is not ableble in c
     
     C c=new C();
     c.m1();
     c.m2();
     
     P p1=new C();
     p1.m1();
    // p1.m2();  //cunctructor can same but p can't call c
     
    // C c1=new P();//not allow
 }
}