package inheritance;

public class Example {
   private int a;
   
   public void setA(int a) {
	   if(a>0) {
		   this.a=a;
	   }
	   else {
		   System.out.println("Don't pass negative number");
	   }
   }


public int getA() {
	   return a;
   }

@Override
public String toString() {
	return "Example [a=" + a + "]";
}
}


