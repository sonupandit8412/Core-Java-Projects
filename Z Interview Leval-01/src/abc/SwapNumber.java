package abc;
import java.util.Scanner;
public class SwapNumber {

	public static void main(String[] args) {
		int x,y,temp;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter thr x");
		x=s.nextInt();
		
		System.out.println("Enter the y");
		y=s.nextInt();
		
		System.out.println("x : "+x+",  y :"+y);
		
		temp=x;
		x=y;
		y=temp;
		System.out.println("x : "+x+",  y :"+y);

	}

}
