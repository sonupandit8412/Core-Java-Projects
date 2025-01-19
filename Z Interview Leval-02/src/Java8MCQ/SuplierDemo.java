package Java8MCQ;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class SuplierDemo implements Supplier<String> {

	@Override
	public String get() {
		// TODO Auto-generated method stub
		return "Hello Suplier";
	}
	public static void main(String[] args) {
        Supplier<String> sup=new SuplierDemo();
        System.out.println(sup.get());

        Supplier<String> sp=()->{return "Hello consumer Lembda";
        };
        System.out.println(sp.get());
        
        List<String> ls=Arrays.asList();
        System.out.println(ls.stream().findAny().orElseGet(()->"Hi java viewars"));
	}
}
