package constructor;

import java.util.Scanner;
public class Test_Demo {

	static int sid;
	static String name;
	static String course;
	static double fee;
	
	public Test_Demo(int sid,String name,String course,double fee) {
		this.sid=sid;
		this.name=name;
		this.course=course;
		this.fee=fee;
	}
	public static void m1() {
		System.out.println("sid: "+sid);
		System.out.println("name: "+name);
		System.out.println("course: "+course);
		System.out.println("fee: "+fee);
	}
	public static void main(String[] args) {
		System.out.println("Main start");
		Scanner s=new Scanner(System.in);
		int sid=s.nextInt();
		String name=s.nextLine();
		String course=s.nextLine();
		double fee=s.nextDouble();
		Test_Demo t=new Test_Demo(sid, course, course, fee);
		
	}

}
