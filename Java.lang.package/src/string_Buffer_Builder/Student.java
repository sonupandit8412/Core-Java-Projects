package string_Buffer_Builder;

public class Student {
	
	String name;
	int rollNo;
	 Student(String name,int rollNo){
		 this.name=name;
		 this.rollNo=rollNo;
	 }

	public static void main(String[] args) {
		Student s1=new Student("Durga",101);
		Student s2=new Student("Ravi",102);
		Student s3=new Student("Durga",101);
		Student s4=s1;
	
		System.out.println(s1==s2);//false
		System.out.println(s1.equals(s2));//false
		System.out.println(s1==s3);//false
		System.out.println(s1.equals(s3));//false
		System.out.println(s1.equals(s4));//true
		
		
	}

}
