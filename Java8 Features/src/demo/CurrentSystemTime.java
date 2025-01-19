package demo;

import java.time.*;

public class CurrentSystemTime {

	public static void main(String[] args) {
		LocalTime time=LocalTime.now();
		System.out.println(time);
		
		
		int h=time.getHour();
		int m=time.getMinute();
		int s=time.getSecond();
		int n=time.getNano();
		
		System.out.printf("\n%d:%d:%d:%d",h,m,s,n );
		System.out.println("\n");
		
		LocalDateTime dt=LocalDateTime.now();
		System.out.println(dt);
		
		int dd=dt.getDayOfMonth();
		int mm=dt.getMonthValue();
		int yy=dt.getYear();
		System.out.printf("\nDate: %d-%d-%d", dd,mm,yy);
		
		int h1=dt.getHour();
		int m1=dt.getMinute();
		int s1=dt.getSecond();
		int n1=dt.getNano();
	    System.out.printf("\n\nTime : %d:%d:%d:%d",h1,m1,s1,n1);

	}

}
