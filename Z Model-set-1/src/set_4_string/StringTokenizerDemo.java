package set_4_string;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		String str="My name is sonu kumar pandit";
		StringTokenizer st=new StringTokenizer(str," ");
		
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
        
		System.out.println("-----------------------");
		StringTokenizer st2=new StringTokenizer("My,name,is,dk,boss",",");
		System.out.println(st2.nextToken());
		System.out.println("-----------------------");
		while(st2.hasMoreElements()) {
			System.out.println(st2.nextToken());
		}
		
		System.out.println("-----------------------");
		StringTokenizer st3=new StringTokenizer("12-02-2014","-");
		
		while(st3.hasMoreElements()) {
			System.out.println(st3.nextToken());
		}	
	}
}





















