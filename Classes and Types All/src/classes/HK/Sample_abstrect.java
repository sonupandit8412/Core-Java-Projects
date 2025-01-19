package classes.HK;

abstract class Example1{
	abstract void m1();
	abstract void m2();
}

class Sample_abstrect extends Example1 {
    void m1() {
    	System.out.println("m1");
    }
    void m2() {
    	System.out.println("m2");
    }
	public static void main(String[] args) {
		Sample_abstrect s=new Sample_abstrect();
		s.m1();
		s.m2();

	}

}
