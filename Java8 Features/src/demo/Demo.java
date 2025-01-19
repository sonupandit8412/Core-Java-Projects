package demo;

import java.util.stream.Stream;

public class Demo {
       public static void main(String[]args) {
//    	   double number=27;
//    	   number%=-3;
//    	   number+=10;
//    	   number*=-4;
//    	   System.out.println(number);
//    	   System.out.println();
    	   
    	   Stream<Integer> nums=Stream.of(1,2,3,4,5);
    	   nums.filter(n->n%2==0);
    	   nums.forEach(p->System.out.print(p));
       }
}
