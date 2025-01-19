package utility_Classes_Collection;
import java.util.*;
public class CollectionSortDemo2 {

	public static void main(String[] args) {
		ArrayList l=new ArrayList();
        l.add("F");
        l.add("A");
        l.add("Z");
        l.add("K");
        l.add("L");
        
        System.out.println("Before Shorting: "+l);//[F, A, Z, K, L]
        Collections.sort(l,new MyComprator());
        System.out.println("After Sorting: "+l);//[Z, L, K, F, A]

	}


}

