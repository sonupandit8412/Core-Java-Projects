package string_Buffer_Builder;

public class String_Class_Method {

	public static void main(String[] args) {
		String s="DurgaSoft";
		
		System.out.println(s.charAt(3));//g
		//System.out.println(s.charAt(30));
		
		System.out.println("-----------");
		
		System.out.println(s.equals("java"));//false
		System.out.println(s.equalsIgnoreCase("DurgaSoft"));//true
		
		System.out.println("-----------");
		
		s=s.concat("Solution");
		//s=s+"Software";
		//s+="Software";
		System.out.println(s);
		
		System.out.println("-----------");
		
		System.out.println(s.length());
		String s1="abababababa";
		System.out.println(s1.replace('a','b'));
		
		System.out.println("-----------");
		
		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());
		
		System.out.println("-----------");
		
		String s2="    Sonu Kumar";
		System.out.println(s2.trim());
		System.out.println(s.indexOf('S'));//5
		
		System.out.println("-----------");
		
		System.out.println(s.lastIndexOf('u'));
		System.out.println(s1.replace('b','d'));
		
		System.out.println("-----------");
		
		
		
		
		

	}

}
