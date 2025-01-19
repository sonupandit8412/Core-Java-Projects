package inheritance;

public class Overloding_Sting_Obj {

	public void m1(String s) {
		System.out.println("String Version");
	}
	public void m1(Object o) {
		System.out.println("Object Version");
	}
	public void m1(StringBuffer sb) {
		System.out.println("StringBuffer version");
	}
	public void m1(int i,float f) {
		System.out.println("int-float method");
	}
	public void m1(float f,int i) {
		System.out.println("float-int Method");
	}
	
	public static void main(String[] args) {
		Overloding_Sting_Obj o=new Overloding_Sting_Obj();
		o.m1("sonu");//string version
		o.m1(new Object());//object version
		//o.m1(null);//string version
		o.m1(new StringBuffer());//StringBuffer version
        o.m1(10,10.5f);//INT-FLOAT method
        o.m1(10.5f,10);//float-int method
      //o.m1(10,10);//CE
      //o.m1(10.5f,10.5f);//CE
       
	}

}
