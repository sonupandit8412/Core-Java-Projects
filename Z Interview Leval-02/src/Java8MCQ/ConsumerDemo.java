package Java8MCQ;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {

	public static void main(String[] args) {
		Consumer<Integer> cn=(t)->System.out.println("Print: "+t);
        cn.accept(10);
        cn.accept(20);
        cn.accept(30);
        cn.accept(40);
        
        List<Integer> l=Arrays.asList(1,2,3,4,5);
        l.stream().forEach(k->System.out.println("Number: "+k));
	}

}
