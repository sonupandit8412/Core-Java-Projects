
public class Student {
	int eNo;
	String eName;
	String course;
	double fee;
}
class Student1{
	public void Display() {
		Student s=new Student();
		s.eNo=452;
		s.eName="sonu pandit";
		s.course="core java";
		s.fee=2500;
		
		System.out.println(s.eNo);
		System.out.println(s.eName);
		System.out.println(s.course);
		System.out.println(s.fee);
	}
}
class Student2{
	Student getStudent() {
		Student s=new Student();
		s.eNo=963;
		s.eName="Anup kumar";
		s.course="oracle";
		s.fee=3500;
		
		System.out.println(s.eNo);
		System.out.println(s.eName);
		System.out.println(s.course);
		System.out.println(s.fee);
		return s;
	}
}


















