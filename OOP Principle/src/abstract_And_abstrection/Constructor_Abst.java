package abstract_And_abstrection;

abstract class Person1{
	String name;
	int age;
	 public abstract void m1();
	Person1(String name,int age){
		this.name=name;
		this.age=age;
	}
}

class Student1 extends Person1{
	int rollno;
	int marks;
	
	Student1(String name,int age,int rollno,int marks){
		super(name,age);
		this.rollno=rollno;
		this.marks=marks;
	}
	public String toString() {
		return "Name: "+name+
				"\nAge: "+age+
				"\nRollNo: "+rollno+
				"\nMarks: "+marks;
	}
	@Override
	public void m1() {
		
		
	}
	
}

class Constructor_Abst {

	public static void main(String[] args) {
		Student1 s=new Student1("HK",48,101,90);
		System.out.println(s);
	}
}
