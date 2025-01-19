package newOperater_Constructor;

public class Student {
	String clg;
	String name;
	int rollno;
	String branch;
	String course;
	double fee;
	
	Student(String clg,String name,int rollno,String branch,String course,double fee){
		this.clg=clg;
		this.name=name;
		this.rollno=rollno;
		this.branch=branch;
		this .course=course;
		this.fee=fee;
	}
	public String toString() {
		return  "Collage: "+clg+
				"\nName: "+name+
				"\nRollno: "+rollno+
				"\nBranch: "+branch+
				"\nCourse: "+course+
				"\nFee: "+fee;
	}

	public static void main(String[] args) {
		
		Student s=new Student("Durga Soft","Durga",101,"CS","Java",2500);
		Student s1=new Student("NIT","HK",102,"ME","Oracle",2000);
		Student s2=new Student("PCST","Sonu",103,"CE","JavaScript",1500);
		Student s3=new Student("SIT","Tony",104,"EC","Python",3500);
		
		System.out.println("===First Student==="+"\n"+s+"\n===Second Student==="+"\n"+s1+"\n===Third Student==="+"\n"+s2+"\n===Student four==="+"\n"+s3);
		

	}

}
