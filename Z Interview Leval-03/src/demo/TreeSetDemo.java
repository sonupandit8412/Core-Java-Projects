package demo;
import java.util.*;
public class TreeSetDemo {

	public static void main(String[] args) {
		Set st=new TreeSet();
		st.add(10);
		st.add(15);
		st.add(0);
		st.add(5);
		st.add(20);
		st.add(20);
		//st.add(null);
		//st.add("sonu");
		System.out.println(st);
        st.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
	}

}
