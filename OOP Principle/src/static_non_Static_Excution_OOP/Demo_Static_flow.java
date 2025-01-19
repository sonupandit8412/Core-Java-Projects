package static_non_Static_Excution_OOP;

public class Demo_Static_flow {
    static int a=m1();
    
    static {
    	System.out.println(Demo_Static_flow.x);
    	m1();
    	System.out.println(m1());
    }
    Demo_Static_flow(){
    	System.out.println("Constructor");
    	System.out.println(x);
    	m1();
    	
    }
    static int x=10;
    
    public static int m1() {
    	System.out.println("M1 Method");
    	
    	return 10;
    }
    public static void main(String[]args) {
    	System.out.println("Main Start");
    	Demo_Static_flow d=new Demo_Static_flow();
    }
}
