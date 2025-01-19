package abstract_And_abstrection;

abstract class Person{
	String name;
	int age;
}

class Student extends Person{
	int rollno;
	int marks;
	
	Student(String name,int age,int rollno,int marks){
		this.name=name;
		this.age=age;
		this.rollno=rollno;
		this.marks=marks;
	}

	@Override
	public String toString() {
		return "Rollno: " + rollno + "\nMarks: " + marks;
	}
	
}
class Teacher extends Person{
	double salary;
	String subject;
	
	Teacher(String name,int age,double salary,String subject){
		this.name=name;
		this.age=age;
		this.salary=salary;
		this.subject=subject;
	}
	public String toString() {
		return "Name: "+name+
				"\nAge: "+age+
				"\nSalary: "+salary+
				"\nSubject: "+subject;
	}
	
}

class Boy extends Teacher{
	double salary;
	String subject;
	String location;
	
	Boy(String name,int age,double salary,String subject,String location){
		super(name,age,salary,subject);
		this.name=name;
		this.age=age;
		this.salary=salary;
		this.subject=subject;
		this.location=location;
		
	}
	public String toString() {
		return "Name: "+name+
				"\nAge: "+age+
				"\nSalary: "+salary+
				"\nSubject: "+subject+
				"\nLocation: "+location;
	}
	
}


public class Test {

	public static void main(String[] args) {
		Student s=new Student("Durga",48,109,90);
        System.out.println(s);
        
        System.out.println();
        Teacher t=new Teacher("HK",47,2500,"Java");
        System.out.println(t);
        System.out.println();
        
        Boy b=new Boy("BK",49,3500,"Python","Hyderabad");
        System.out.println(b);
	}
	

}
