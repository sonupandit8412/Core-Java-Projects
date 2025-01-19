package string_Buffer_Builder;

public class Demo_String_Buffer {

	public static void main(String[] args) {
		String s=new String("Durga");
		s.concat("Software");
		System.out.println(s);//Durga
		
		System.out.println("-----------");
		
		StringBuffer sb=new StringBuffer("durga");
		sb.append("soft");
		System.out.println(sb);//durgasoft
		
		System.out.println("-----------");
		
		String s1=new String("durga");
		String s2=new String("durga");
		System.out.println(s1==s2);//false
		System.out.println(s1.equals(s2));//true
		
		System.out.println("-----------");
		
		StringBuffer sb1=new StringBuffer("durga");
		StringBuffer sb2=new StringBuffer("durga");
		System.out.println(sb1==sb2);//false
		System.out.println(sb1.equals(sb2));//false
		
		
	}
}
