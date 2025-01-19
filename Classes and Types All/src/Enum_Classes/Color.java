package Enum_Classes;

enum Color {
    RED,BLUE,GREEN;
	static int a=10;
	int x=20;
	
	static void m1() {
		System.out.println("SM");
	}
	void m2() {
		System.out.println("SB");
	}
	static {
		System.out.println("SB");
	}
	{
		System.out.println("NSB");
	}
	Color(){
		System.out.println("No-args constructor");
		this.x=50;
	}
	Color(int x){
		System.out.println("Int -args constructor");
	}
	//abstract void m3();
	
	public static void main(String[] args) {
		
    System.out.println("Color main");
	}
    class A{};
}//color close
