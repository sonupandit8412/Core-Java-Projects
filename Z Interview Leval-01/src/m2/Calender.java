package m2;

import java.util.Scanner;

public class Calender {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter Year");
        int year=sc.nextInt();
        System.out.println("Enyer Month");
        int month=sc.nextInt();
        System.out.println("Enter day");
        int day=sc.nextInt();
        
        int y,m,d = 0;
        y=2022-year;
        m=12*y+10-month;
        //31 28 31 30 31 30 31 31 30 31 30 31
        try {
			if(month==04 || month==06 || month==9 || month==11) {
				d=30*m+1-day;
			}
			else if(month==02 & year%4==0) {
				d=28*m+1-day;
				
			}
			else if(month==01 || month==03 || month==05 || month==07 || month==8 || month==10 || month==12) {
				d=365*m+1-day;
			}
			else {
				d=29*m+1-day;
			}
			System.out.println("("+y+"/"+m+"/"+d+")");
	        System.out.println("("+y+"/"+m/144+"/"+d/m/m+")");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
        
        
	}

}
