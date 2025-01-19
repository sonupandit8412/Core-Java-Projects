package mixMCQ;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDupNumber {

	public static void main(String[] args) {
		List<Integer> l1=Arrays.asList(10,10,20,20,30,30,40,50);
        System.out.println("With duplicate \n"+l1);
        
        List<Integer> l2=l1.stream().distinct().collect(Collectors.toList());
        System.out.println("without Duplicate \n"+l2);
	}
}
