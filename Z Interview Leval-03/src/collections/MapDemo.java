package collections;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
public class MapDemo {

	public static void main(String[] args) {
		Map map=new HashMap();
		map.put(1, "sonu");
		map.put(2, "raj");
		map.put(4, "pooja");
		map.put(1, "raja");
		map.put(5, null);
		map.put(6, 100);
		map.put(3, "rani");
		System.out.println(map);
		
		System.out.println(map.get(3));
        map.remove(3);
        System.out.println(map);
        System.out.println(map.isEmpty());
        System.out.println(map.containsKey(7)+"   "+map.containsKey(5));
        System.out.println(map.containsValue("pooja")+"   "+map.containsValue("pandit"));
        System.out.println(map.size());
        map.replace(1, "Moona");
        System.out.println(map);
        
        System.out.println(map.get(6));
        Set s=map.keySet();
        System.out.println(s);
        Collection c=map.values();
        System.out.println(c);
        Set s1=map.entrySet();
        Iterator itr=s1.iterator();
        System.out.println(itr);
        map.clear();
        System.out.println(map);

	}

}










