package withoutThreadVariable;

public class ReverseString {

	public static void main(String[] args) {
		int l;
		
		String s1="Welcome in java World";
		String s2="";
		
		l=s1.length();
		
		for(int i=l-1; i>=0; i--) {
			s2=s2+s1.charAt(i);
			
		}
        System.out.println(s2);
	}

}
