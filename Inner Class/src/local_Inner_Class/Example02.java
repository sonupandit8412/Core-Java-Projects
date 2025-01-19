package local_Inner_Class;

interface Example{
  void m3();
}

class AB{
	Example m1() {
		class B implements Example{
			public void m3() {
				System.out.println("B m3");
			}
		}
		B b=new B();
		m2(b);
		return b;
	}
	void m2 (Example e) {
		e.m3();
	}
}

class Example02{
	public static void main(String[]args) {
		AB a=new AB();
//		Example e=a.m1();
//		e.m3();
		new AB().m1().m3();
	}
}










