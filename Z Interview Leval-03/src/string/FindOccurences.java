package string;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FindOccurences {

	public static void main(String[] args) {
		String str="Communication";
		//str=str.toLowerCase();
		Map<String,Long> map=Arrays.stream(str.split("")).
				collect(Collectors.groupingBy(s->s,LinkedHashMap::new,Collectors.counting()));
		System.out.println(map+"\n");
		
		Map<String ,Long> result=Arrays.stream(str.split("")).
				collect(Collectors.groupingBy(s->s,LinkedHashMap::new,Collectors.counting()));
		System.out.println(result+"\n");
		
		Map<String,Long> res=Arrays.stream(str.split("")).
				collect(Collectors.groupingBy(k->k,LinkedHashMap::new,Collectors.counting()));
		System.out.println(res+"\n");
		
		Map<String,Long> rest=Arrays.stream(str.split("")).map(String::toLowerCase).
				collect(Collectors.groupingBy(s->s,LinkedHashMap::new,Collectors.counting()));
		System.out.println(rest+"\n");
	}
}
