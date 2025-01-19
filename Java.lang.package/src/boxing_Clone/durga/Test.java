package boxing_Clone.durga;

public class Test {
	
	static Integer I=0;  //AutoBoxing
	
	public static void m1(Integer k) {
		int m=k;         //AutoUnboxing
		System.out.println(m);
				
	}
	public static void main(String[] args) {
		int i=I;         //AutoUnBoxing
		m1(i);
	}
	
		

}
