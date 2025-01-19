package generics_in_Collection;
import java.util.*;

import com.Collection.Demo.DurgaSir.Enumrator_Demo;
public class NonEenericAL {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add("a");
		a.add("b");
		a.add("c");
		
		Iterator itr=a.iterator();
		
		while(itr.hasNext()) {
			Object obj=itr.next();
			String s=(String)obj;
			
			System.out.println(s.toUpperCase());
		}

	}

}
