package area_Volum_Circumfarance;
import java.util.Scanner;
public class Hexagon {

	public static void main(String[] args) {
		int side;
		
		Scanner s=new Scanner(System.in);
        System.out.println("Enter side value");
        side=s.nextInt();
        
        double area=(3*Math.sqrt(3)*side*side)/2;
        System.out.println("Area of Hexagon: "+area);
	}

}
