package map_collection;
import java.util.*;
public class TreeMap_Demo {

	public static void main(String[]args) {
		TreeMap m=new TreeMap();
		m.put(100,"ZZZ");
		m.put(103,"YYY");
		m.put(101,"XXX");
		m.put(104,106);
		//m.put("FFF","XXX");
		//m.put(null,"XXX");
		
		System.out.println(m);
	}
}
