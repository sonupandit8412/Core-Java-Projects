package anonymous_inner_class;

interface Ab{
	void m1();
}

class Demo_Test{
	//new A(){};
	//static A a1=new A() {};
	//A a2=new A() {};
	//m1(new A() {});
	
	public static void main(String[]args) {
		System.out.println("main");
		//new A() {};
		//new A();
		
		//m1(new A() {});
		//A a3=new A() {};
		//m1(a3);
		
	}
	static void m1(Ab a) {
		a.m1();
	}
}





