package map_collection;
import java.util.*;
public class TreeMap_Comp_Demo {

	public static void main(String[] args) {
		TreeMap t=new TreeMap(new MyComperator());
        t.put("XXX",10);
        t.put("AAA",20);
        t.put("ZZZ",30);
        t.put("LLL",40);
        System.out.println(t);//{AAA=20, LLL=40, XXX=10, ZZZ=30}

	}

}
