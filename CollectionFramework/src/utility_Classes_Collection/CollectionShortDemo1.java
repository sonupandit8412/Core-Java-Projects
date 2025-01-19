package utility_Classes_Collection;
import java.util.*;
public class CollectionShortDemo1 {

	public static void main(String[] args) {
		ArrayList l=new ArrayList();
		l.add("Z");
		l.add("A");
		l.add("K");
		l.add("N");
		
		System.out.println("Before Shorting: "+l);//[Z,A,K,N]
		Collections.sort(l);
		System.out.println("After Shorting: "+l);//[A,K,N,Z]

	}

}
