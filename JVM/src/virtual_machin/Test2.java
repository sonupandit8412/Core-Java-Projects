package virtual_machin;

class Student2{
	public String getName() {
		return null;
	}
	public int getMarks() {
		return 10;
	}
}

class Test2 {

	public static void main(String[] args) {
		Student2 s1=new Student2();
		Class c1=s1.getClass();
		Student2 s2=new Student2();
		Class c2=s2.getClass();
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
		System.out.println(c1==c2);

	}

}
