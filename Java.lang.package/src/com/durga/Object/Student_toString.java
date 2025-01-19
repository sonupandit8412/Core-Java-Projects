package com.durga.Object;

public class Student_toString {
	String name;
	int rollNo;
	
	Student_toString(String name,int rollNo){
		this.name=name;
		this.rollNo=rollNo;
	}
	@Override
	public String toString() {
		return "Name:"+name+","+"RollNo:"+rollNo;
	}

	public static void main(String[] args) {
		Student_toString s=new Student_toString("Durga",101);
		System.out.println(s);
		
		Student_toString s2=new Student_toString("Ravi",102);
		System.out.println(s2);
		

	}

}
