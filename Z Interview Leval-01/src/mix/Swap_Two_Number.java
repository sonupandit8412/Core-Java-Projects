package mix;
import java.util.*;
public class Swap_Two_Number {

	public static void main(String[] args) {
		 int x;
	        int y;
	        int temp;
		Scanner s=new Scanner(System.in);
       
        System.out.println("Enter the x");
        x=s.nextInt();
        System.out.println("Enter the y");
        y=s.nextInt();
        
        System.out.println("x: "+x+" "+", y: "+y);
       
        temp=x;
        x=y;
        y=temp;
        System.out.println("x: "+x+" "+", y: "+y);
	}
}
