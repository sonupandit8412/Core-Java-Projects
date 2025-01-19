package stringTokenizer;
import java.util.StringTokenizer;
public class StringTokenizer_Demo {

	public static void main(String[] args) {
		
		String s="Hari Krishana,naresh tech";
		
		StringTokenizer st=new StringTokenizer(s);
		System.out.println(st.countTokens());
		System.out.println(st.hasMoreElements());
		System.out.println(st.nextToken());
		System.out.println(st.nextElement());
		System.out.println(st.nextToken());
		
		System.out.println("****************");
		StringTokenizer  s1=new StringTokenizer(s,"r");
		System.out.println(s1.countTokens());
		System.out.println(s1.hasMoreTokens());
		//System.out.println(s1.hasNextToken());
		System.out.println(s1.nextElement());
		System.out.println(s1.nextToken());

		System.out.println("=================");
		StringTokenizer s2=new StringTokenizer(s,"r",true);
		System.out.println(s2.countTokens());
		System.out.println(s2.hasMoreElements());
		//System.out.println(s2.hasNextToken());
		System.out.println(s2.nextElement());
		System.out.println(s2.nextToken());
	}

}
