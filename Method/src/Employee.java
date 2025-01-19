
public class Employee {
	int eNo;
	String eName;
	double sal;
	String dept;
}
class company{
	void display(Employee e) {
		System.out.println(e.eNo);
		System.out.println(e.eName);
		System.out.println(e.sal);
		System.out.println(e.dept);
	}

void annualSal(Employee e) {
	System.out.println("Annual sal: "+(e.sal*12));
}
void incrSal(Employee e,int per) {
	e.sal=e.sal*(e.sal*per)/100;
}
}