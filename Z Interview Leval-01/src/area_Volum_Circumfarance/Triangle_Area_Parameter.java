package area_Volum_Circumfarance;
import java.util.Scanner;
public class Triangle_Area_Parameter {

	public static void main(String[] args) {
		int h;
		int b;

		Scanner s=new Scanner(System.in);
		System.out.println("Enter the hight value");
		h=s.nextInt();
		System.out.println("Enrer the base value");
		b=s.nextInt();
		
		System.out.println("hight: "+h+"\nbase: "+b);
		System.out.println("Area of triangle is: "+h*b/2);
		
		
	}
}
