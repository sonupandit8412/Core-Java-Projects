package string;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		StringTokenizer st=new StringTokenizer("My name is sonu kumar pandit"," ");
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
			//StringBuffer sb=new StringBuffer(st.nextToken(","));
			//StringBuilder sb=new StringBuilder(st.nextToken());
			//sb.reverse();
			 
			//System.out.println(st);
//			StringBuffer sb1=new StringBuffer(st.nextToken(","));
//			sb1.reverse();
//			System.out.println(sb1);
		}
		
		System.out.println("---------------------");
		StringTokenizer st2=new StringTokenizer("my,name,is,sonu,kumar,pandit",",");
		System.out.println(st2.nextToken());
		
		System.out.println("---------------------");
		while(st2.hasMoreTokens()) {
			System.out.println(st2.nextToken());
		}
		System.out.println("---------------------");
		StringTokenizer st3=new StringTokenizer("13-03-200","-");
		//System.out.println(st3.nextToken());
		
		while(st3.hasMoreTokens()) {
			System.out.println(st3.nextToken());
		}
	}

}
