package map_collection;
import java.util.*;
public class WeekHashMap_Demo {

	public static void main(String[] args) throws InterruptedException {
		HashMap m=new HashMap();
		Temp t=new Temp();
		m.put(t, "Durga");
		System.out.println(m);
		
		t=null;
		System.gc();
		Thread.sleep(5000);
        System.out.println(m);
	}

}
