package area_Volum_Circumfarance;
import java.util.Scanner;
public class Rhombus {

	public static void main(String[] args) {
		int d1;
		int d2;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter value of d1");
		d1=s.nextInt();
		System.out.println("Enter value of d2");
		d2=s.nextInt();
		
		double area=(d1*d2)/2;
		System.out.println("Area of Rhombus is : "+area);
	}

}
