package string_Buffer_Builder;

public class StringDemo_Buff {
	String name;
	
	StringDemo_Buff(String i){
		this.name=name;
	}

	public static void main(String[] args) {
		StringDemo_Buff s=new StringDemo_Buff("Durga");
		String s1=new String("durga");
		String s2=new String("durga");
		String s3=s1;
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		System.out.println(s3==s1);
		
		System.out.println("-----");
		
		StringBuffer sb1=new StringBuffer("Durga");
		StringBuffer sb2=new StringBuffer("Durga");
		StringBuffer sb3=sb1;
		System.out.println(sb1==sb2);
		System.out.println(sb1.equals(sb2));
		System.out.println(sb3.equals(sb1));
		
	}
}
