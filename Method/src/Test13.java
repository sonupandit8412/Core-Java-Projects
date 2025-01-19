
public class Test13 {

	public static void main(String[] args) {
		Employee e1=new Employee();
		
		company c1=new company();
		c1.display(e1);
		System.out.println();
		
		e1.eNo=123;
		e1.eName="sonu";
		e1.dept="CJ";
		e1.sal=1000;
		
		c1.display(e1);
		System.out.println();
		
		c1.annualSal(e1);
		System.out.println();
		
		c1.incrSal(e1,100);
		System.out.println("update sal: "+e1.sal);

	}

}
