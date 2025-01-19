package static_Inner_Class1;

class Example04 
{
	static{
		System.out.println("Outer class ");
	}

	Example04(){
		System.out.println("Outer class constructor");
	}

	static class A
	{
		static{
			System.out.println("Inner class is loded");
		}
		A(){
			System.out.println("Inner Class constructor");
		}
		static void m1(){
			System.out.println("inner class static method");
		}
		void m2(){
			System.out.println("Inner class NON-Static Method");
		}
		public static void main(String[]args){
			System.out.println("Inner class main");
			Example04.m3();
			Example04 e=new Example04();
			e.m4();
		}
	}
	static void m3(){
		System.out.println("Outter class Static method");
	}
	void m4(){
		System.out.println("Outer class NON-static metod");
	}
	public static void main(String[]args){
		System.out.println("Outer Class Main");
        A.m1();
		A a=new A();
		a.m2();
	}
}
