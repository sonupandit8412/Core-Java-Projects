package mixMCQ;
import java.util.*;
import java.util.stream.*;


public class OccerenceCount {

	public static void main(String[] args) {
		String str="Communication";
		
		Map<String,Long> result=Arrays.stream(str.split("")).map(String::toLowerCase)
			.collect(Collectors.groupingBy(s->s,LinkedHashMap::new,Collectors.counting()));
		
	
		System.out.println(result);

	}
}
