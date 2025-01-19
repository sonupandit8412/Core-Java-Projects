package anonymous_inner_class;

interface Example4{
	void m1();
}

public class Test02 {

	public static void main(String[] args) {
		Example4 e=new Example4(){
			public void m1() {
				System.out.println("Anonymous override Method");
				m2();
				
			}
			public void m2() {
				System.out.println("Anonymous Own method");
			}
		};
         e.m1();
        // e.m2();
	}

}
