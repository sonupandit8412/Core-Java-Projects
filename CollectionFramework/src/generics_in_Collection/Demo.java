package generics_in_Collection;
import java.util.*;
public class Demo {

	public static void main(String[] args) {
		String s[]=new String[1000];
		s[0]="Durga";
		s[1]="Ravi";
		//s[2]=new Integer(10);
		s[2]="Siva";
		System.out.println(s);
		System.out.println("===Array add===");
		
		ArrayList l=new ArrayList();
		l.add("Durga");
		l.add("Sonu");
		l.add(10);
		l.add(null);
		l.add(12.56);
		System.out.println(l);
		
		String name1=(String)l.get(0);
		String name2=(String)l.get(1);
		//String name3=(Strinf)l.get(2);
        System.out.println("Name1: "+name1);
        System.out.println("Name2: "+name2);
        System.out.println("==rype casting==");
        
        s[0]="durga";
        
        String Name1=s[0];
        System.out.println("Name1: "+Name1);
        
        l.add("durga");
        
       // String name01=l.get(0);
        String name01=(String)l.get(0);
        System.out.println(name01);
        
        System.out.println("===Generics with===");
        ArrayList<String> al=new ArrayList<String>();
        al.add("HARI");
        al.add("Ravi");
       // al.add(new Integer(10));
        al.add("Siva");
        
        System.out.println(al);
        String name02=al.get(2);
        System.out.println(name02);
        
        System.out.println("===Testing===");
        List<String> l2=new ArrayList<String>();
        Collection<String> l3=new ArrayList<String>();
        //ArrayList<Object>  l4=new ArrayList<String>();
       // ArrayList<int> l5=new ArrayList<int>();
	}

}




















