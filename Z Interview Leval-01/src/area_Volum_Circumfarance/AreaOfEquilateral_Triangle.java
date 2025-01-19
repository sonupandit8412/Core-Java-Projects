package area_Volum_Circumfarance;
import java.util.Scanner;
public class AreaOfEquilateral_Triangle {

	public static void main(String[] args) {
		int a;
		
		Scanner s=new Scanner(System.in);
        System.out.println("Entre the Side value");
        a=s.nextInt();
        
        double area=Math.sqrt(3)/4*(a*a);
        System.out.println("Area of Equilatral Triangle is: "+area);
        System.out.println();
        System.out.println("Perameter of Equilateral Triangle is : "+(a+a+a));
	}

}
