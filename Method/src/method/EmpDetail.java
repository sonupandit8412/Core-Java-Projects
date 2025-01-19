package method;

public class EmpDetail {

	public static void main(String[] args) {
		
		
		Employee e1=new Employee();
		
		company c1=new company();
		c1.display(e1);
		System.out.println();
		
		e1.eNo=123;
		e1.eName="sonu kumar";
		e1.sal=10000;
		e1.dep="core java";
		
		
		c1.display(e1);
		System.out.println();
		
		c1.annualSal(e1);
		System.out.println();
		
		c1.incSal(e1,100);
		System.out.println("update sal:"+e1.sal);
		

	}

}
