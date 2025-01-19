package method;

public class Employee {
	int eNo;
	String eName;
	double sal;
	String dep;
}
class company{
	void display(Employee e) {
		System.out.println(e.eNo);
		System.out.println(e.eName);
		System.out.println(e.sal);
		System.out.println(e.dep);
	}
	void annualSal(Employee e) {
		System.out.println("annual sal:"+(e.sal*12));
	}
	void incSal(Employee e,int per) {
		e.sal=e.sal*(e.sal*per)/100;
	}
}