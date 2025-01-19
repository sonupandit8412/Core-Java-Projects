package newaa;
import java.util.Scanner;
public class HFC {
	
	static int hfc(int x,int y) {
		int i;
		for(i=x; i>=1; i--) {
			if(x%i==0 && y%i==0) {
				break;
			}
		}
		return i;
	}

	public static void main(String[] args) {
		int x;
		int y=-1;
		
		Scanner sc=new Scanner(System.in);
        
		System.out.println("Enter the value of HCF/GDC");
		while(true) {
			x=sc.nextInt();
			
			if(x<1) 
				break;
				
				else if(y==-1) 
					y=x;
					
					else if(x<y)
						y=hfc(x,y);
					
						else
							y=hfc(y,x);
			}
			System.out.println("HFC/CGP is : "+y);
		}
}




