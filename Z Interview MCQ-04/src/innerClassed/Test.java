package innerClassed;

public class Test {

	public static void main(String[] args) {
		StaticInner st=new StaticInner();
		StaticInner.A a=new StaticInner.A();
		
		st.m4();
		st.m3();
		
		a.m1();
		a.m2();
        
	}

}
