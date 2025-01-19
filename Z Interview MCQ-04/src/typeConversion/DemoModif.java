package typeConversion;

public class DemoModif {
       static int a=m1();
       
    public static  int  m1() {  	
    	System.out.println("M1");
		return 20;
    }
    static {
    	System.out.println("Static block");
    }
    public DemoModif() {
    	System.out.println("Constructor");
    }
	public static void main(String[] args) {
		//System.out.println(a+"    "+new DemoModif().b);
		DemoModif m=new DemoModif();
      //  m.m1();
	}

}
