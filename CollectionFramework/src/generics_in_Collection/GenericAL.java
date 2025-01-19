package generics_in_Collection;
import java.util.*;
public class GenericAL {

	public static void main(String[] args) {
		ArrayList<String> al=new ArrayList<String>();
		al.add("a");
		al.add("e");
		al.add("b");
		
		Iterator<String> it=al.iterator();
		
		while(it.hasNext()) {
			String s=it.next();
			System.out.println(s.toUpperCase());
		}
	}

}
