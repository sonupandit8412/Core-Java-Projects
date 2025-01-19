package demo.com;

public class Student {
	 private int rollno;
     private String name;
     private String branch;
     private int marks;
     
	public Student() {
		System.out.println("Student Class Loded");
	}
	
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "rollno=" + rollno + "\nname=" + name + "\nbranch=" + branch + "\nmarks=" + marks ;
	}
     
     
}
