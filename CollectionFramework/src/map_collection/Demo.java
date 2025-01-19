package map_collection;
import java.util.*;
public class Demo {

	public static void main(String[] args) {
		HashMap m=new HashMap();
		Integer I1=new Integer(10);
		Integer I2=new Integer(10);
		
		m.put(I1,"Pawan");
		m.put(I2,"Kalyan");
		System.out.println(m);//{10=Kalyan}
		
		System.out.println(I1.equals(I2));//true
		System.out.println(I2.equals(I1));//true
	}
}
