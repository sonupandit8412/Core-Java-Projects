package demo.com;

public class Student1 {
	 private int rollno;
     private String name;
     private String branch;
     private int marks;
     
	public Student1() {
		System.out.println("Student Class Loded");
	}

	public Student1(int rollno, String name, String branch, int marks) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.branch = branch;
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student1 [rollno=" + rollno + ", name=" + name + ", branch=" + branch + ", marks=" + marks + "]";
	}
	
	
}
