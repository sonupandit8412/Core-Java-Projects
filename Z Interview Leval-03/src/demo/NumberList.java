package demo;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class NumberList {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(33);
        list.add(10);
        list.add(45);
        list.add(50);
        list.add(20);
        list.add(10);
        
        System.out.println("Print collection   : "+list);
        List<Integer> list1=list.stream().collect(Collectors.toList());
        System.out.println("Print stream       : "+list1);
        
        List<Integer> list2=list.stream().filter(k->k%2==0).toList();
        System.out.println("Filter list%2      : "+list2);
        
        List<Integer> list3=list.stream().sorted().toList();
        System.out.println("Sorted             : "+list3);
        
        List<Integer> list4=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("Sorted Reverse     : "+list4);
        
        Integer list5=list.stream().max((x,y)->x.compareTo(y)).get();
        System.out.println("Max value          : "+list5);
        
        Integer list6=list.stream().min((x,y)->x.compareTo(y)).get();
        System.out.println("Min Value          : " +list6);
        
        List<Integer> list7=list.stream().distinct().sorted().toList();
        System.out.println("Second large value : "+list7.get(5-2));
        
        List<Integer> list8=list.stream().map(k->k*k).toList();
        System.out.println("Squire of list     : "+list8);
        
        Optional<Integer> list9=list.stream().reduce(Integer::sum);
        System.out.println("Sum of list        : "+list9.get());
        
        Integer list10=list.stream().reduce(0, (a,b)->a+b);
        System.out.println("Sum of list        : " +list10);
        
        IntSummaryStatistics list11=list.stream().mapToInt(x->x).summaryStatistics();
        System.out.println("Max                : "+list11.getMax());
        System.out.println("Min                : "+list11.getMin());
        System.out.println("Sum                : "+list11.getSum());
        System.out.println("Average            : "+list11.getAverage());
        System.out.println("Other              : "+list11.toString());
        
        List<Integer> list12=list.stream().skip(5).toList();
        System.out.println("Skip(5)            : "+list12);
        
        List<Integer> list13=list.stream().limit(5).toList();
        System.out.println("Limit(5)           : "+list13);
        
        List<Integer> list14=list.stream().skip(5).limit(8).toList();
        System.out.println("Limit(8) & skip()5 : "+list14);
        
        System.out.println("Size or length     : "+list.size());
                
    
        Collections.replaceAll(list, 10, 11);
        System.out.println("Replace all        : "+list);
        
	}

}
