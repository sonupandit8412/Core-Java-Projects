package mix;
import java.util.Scanner;
public class Number {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the value");
		int n=s.nextInt();
		for(int i=1; i<=n; i++) {
			//System.out.println(i);//[1,2,3,4,5,6,7,8]
			
//			if(i%2!=0) {
//				System.out.println(i);//[1,3,5,7,9]
//			}
			 if(i%3==0) {
				System.out.println(i);//[3,6,9,12,15,18]
			}
		}
	}
}



