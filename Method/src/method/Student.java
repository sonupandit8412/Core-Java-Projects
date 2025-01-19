package method;

public class Student {
	int eNum;
	String eName;
	String course;
	double fee;
}
class Student1{
	void display() {
		Student s1=new Student();
		s1.eNum=123;
		s1.eName="Sonu Kumar";
		s1.course="java";
		s1.fee=2500;
		
		System.out.println(s1.eNum);
		System.out.println(s1.eName);
		System.out.println(s1.course);
		System.out.println(s1.fee);
	}
}
class Student2{
	Student getStudent(){
		Student s2=new Student();
		s2.eNum=456;
		s2.eName="Monu Kumar";
		s2.course="python";
		s2.fee=3500;
		
		System.out.println(s2.eNum);
		System.out.println(s2.eName);
		System.out.println(s2.course);
		System.out.println(s2.fee);
		
		return s2;
	}
}











