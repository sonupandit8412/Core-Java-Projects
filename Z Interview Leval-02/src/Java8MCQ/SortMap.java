package Java8MCQ;
import java.util.*;
import java.util.Map;
public class SortMap {

	public static void main(String[] args) {
		Map<String,Integer> map=new HashMap<>();
        map.put("eight", 8);
        map.put("four", 4);
        map.put("ten",10);
        map.put("two", 2);
//        
//        List<Entry<String,Integer>> entries=new ArrayList<>(map.entrySet());
//        Collections.sort(entries,(o1,o2)->o1.getKey().compareTo(o2.getKey()));
//        System.out.println(entries);
        
        //comparing by key
//        map.entrySet().stream().sorted(map.Entry.ComparingByKey()).forEach(System.out::println);
	
	    //Comparing by value
//        map.entrySet().stream().sorted(map.Entry.ComparingByValue()).forEach(System.out::println);
        
	}

}
