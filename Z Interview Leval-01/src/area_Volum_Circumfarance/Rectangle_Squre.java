package area_Volum_Circumfarance;
import java.util.Scanner;
public class Rectangle_Squre {

	public static void main(String[] args) {
		int a;
		int l;
		int b;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Rectangle lenth value");
		l=s.nextInt();
		System.out.println("Enter Rectangle base value");
		b=s.nextInt();
		System.out.println("Enter the Square side value");
		a=s.nextInt();
		System.out.println("length: "+l+"\nBase: "+b);
		System.out.println("Rectangle area is: "+(l*b));
		System.out.println("Rectangle perameter is: "+(l+b)*2);
		System.out.println("---------------");
		System.out.println("Side: "+a);
		System.out.println("Square Area is: "+(a*a));
		
		

	}

}
