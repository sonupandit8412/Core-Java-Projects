package area_Volum_Circumfarance;
import java.util.Scanner;
public class Pentagon {

	public static void main(String[] args) {
		int p;
		int a;
		int side;
		
		Scanner s=new Scanner(System.in);
        System.out.println("Enter value of p");
        p=s.nextInt();
        System.out.println("Enter value of a");
        a=s.nextInt();
        System.out.println("Enter the number of side");
        side=s.nextInt();
        
        
        System.out.println("Area of pentagon: "+(Math.sqrt(5)*side*2));
	}

}
