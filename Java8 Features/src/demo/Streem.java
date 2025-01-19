package demo;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streem {

	public static void main(String[] args) {
		//list filter
		List<Integer> list1=List.of(2,4,50,21,22,67);
		list1.stream().forEach(System.out::println);
		System.out.println(list1);
		
		//filter using Streem
		List<Integer> newList1=list1.stream().filter(i->i%2==0).collect(Collectors.toList());
		System.out.println(newList1);
		
		//find Bigest Number
		List<Integer> newList2=list1.stream().filter(i->i>10).collect(Collectors.toList());
		System.out.println(newList2);
		
		//print name using streem
		//String name[]= {"Durga","Uttam","Dutgesh","Ankit"};
		Stream<String> stream1=Stream.of("Durga","Uttam","Dutgesh","Ankit");
		stream1.forEach(e->{System.out.println(e);
		});
		
		//Stream Method
		List<String> names=List.of("Aman","Ankit","Abhinaw","Durgesh");
		List<String> newName=names.stream().filter(e->e.startsWith("A")).collect(Collectors.toList());
		System.out.println(newName);
		
		//for Integer
		List<Integer> numbers=List.of(23,4,2,5,7,9);
		List<Integer> NewNumbers=numbers.stream().map(i->i*i).collect(Collectors.toList());
        System.out.println(NewNumbers);
        
        //new
        newName.stream().forEach(System.out::println );
        
        //sorted
        numbers.stream().sorted().forEach(System.out::println);
        
        //Comparator 
        Integer integer=numbers.stream().min((x,y)->x.compareTo(y)).get();
        
        System.out.println("min ->  "+integer);
        
        //max
        Integer integ=numbers.stream().max((x,y)->x.compareTo(y)).get();
        System.out.println("Max -> "+integ);
        
        
	}

}
