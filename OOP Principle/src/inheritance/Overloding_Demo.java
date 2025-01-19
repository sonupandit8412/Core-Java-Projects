package inheritance;

public class Overloding_Demo {
	
	public void m1(int i) {
		System.out.println("int - arguments");
	}
    public void m1(float f) {
    	System.out.println("float - args");
    }
	public static void main(String[] args) {
		
       Overloding_Demo o=new Overloding_Demo();
       o.m1(10);
       o.m1(10.5f);
       o.m1('a');
       o.m1(10l);
       //o.m1(10.5);
	}

}
