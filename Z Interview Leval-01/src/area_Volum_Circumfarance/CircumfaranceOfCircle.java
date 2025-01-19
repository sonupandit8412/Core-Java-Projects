package area_Volum_Circumfarance;
import java.util.Scanner;
public class CircumfaranceOfCircle {

	public static void main(String[] args) {
		int radius;
		double PI;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter thr radius value");
		radius=s.nextInt();
		System.out.println("Enter PI value");
		PI=s.nextDouble();
		System.out.println("Circumfarance of circle is: "+2*PI*radius);
        System.out.println();
        System.out.println("Area of circle: "+PI*radius*radius);
	}

}
