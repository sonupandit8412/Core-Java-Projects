package abc;
import java.util.*;
public class FibonacciSeries {

	public static void main(String[] args) {
		int first_no=0, second_no=1, result;
		int user_no;
		int count=0;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number");
		user_no=s.nextInt();
		
		while(true) {
			result=first_no+second_no;
			count++;
			if(result>=user_no) 
				break;
			
		
		first_no=second_no;
		second_no=result;
		System.out.println("\nFibonacciNumber ["+count+"] -> "+result);
	}
}
}
