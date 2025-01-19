package p1;

public class EmployeeSalary {
	public double bSal,totSal;
	
	public EmployeeSalary(double a,double b) {
		this.bSal=a;
		this.totSal=b;
	}
	public void getEmployeeSalary() {
		System.out.println("======Employee salary=======");
		 System.out.println("Basic sal: "+bSal);
		 
		 totSal=12*bSal;
		 System.out.println("totSal   : "+totSal);
	}
}
