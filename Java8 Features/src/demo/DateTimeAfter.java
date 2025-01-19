package demo;

import java.time.*;

public class DateTimeAfter {

	public static void main(String[] args) {
		LocalDateTime dt=LocalDateTime.of(1995, Month.MAY,28,12,45);
        System.out.println(dt);
        System.out.println("After Six Month : "+dt.plusMonths(6));
        System.out.println("Before six Month : "+dt.minusMonths(6));
        
        System.out.println("After Six Year : "+dt.plusYears(6));
        System.out.println("Before six Year : "+dt.minusYears(6));
	}

}
