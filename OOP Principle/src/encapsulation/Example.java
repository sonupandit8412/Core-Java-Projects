package encapsulation;

 class Examples {
   private int a;
   
   public void setA(int a) {
	   if(a>0) {
		   this.a=a;
	   }
	   else {
		   System.out.println("Don't pass negative value");
	   }
   }
   public int getA() {
	   return a;
   }
}
public class Example{
public static void main(String[]args) {
	   Examples e=new Examples();
	 //  e.a=50;
	 //  System.out.println(e.a);
	   
	   e.setA(50);
	   System.out.println(e.getA());
	   
	   e.setA(-6);
	   System.out.println(e.getA());
  }
}












