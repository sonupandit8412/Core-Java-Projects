package abc;
import java.util.Scanner;
public class leapYear {

	public static void main(String[] args) {
		int year;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter thr year");
		year=s.nextInt();
		
		if(year%400==0) {
			System.out.println(year+" is leap year");
		}
		else if(year%100==0) {
			System.out.println(year+" is not leap Year");
		}
		else if(year%4==0) {
			System.out.println(year+" is leap year");
		}
		else {
			System.out.println(year+"is not leap year");
		}
		
	}

}
