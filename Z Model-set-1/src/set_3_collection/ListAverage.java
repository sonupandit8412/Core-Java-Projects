package set_3_collection;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;

public class ListAverage {

	public static void main(String[] args) {
	   List<Integer> number=Arrays.asList(3,7,8,1,5,9);
	   double sum=0;
	   
	   for(double no:number) {
		   sum=sum+no;
	   }
       
	   System.out.println("Sum : "+sum);
	   
	   List<Integer> prime=Arrays.asList(2,3,5,7,11,13,17,19,23,29);
	   IntSummaryStatistics status=prime.stream().mapToInt(x->x).summaryStatistics();
	   System.out.println("Highest prime number : "+status.getMax());
	   System.out.println("Lowest Prime Number : "+status.getMin());
	   System.out.println("Sum of all : "+status.getSum());
	   System.out.println("Average of all prime number : "+status.getAverage());
	}  
}


