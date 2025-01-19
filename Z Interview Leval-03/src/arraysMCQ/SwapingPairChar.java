package arraysMCQ;

public class SwapingPairChar {
	
	public static String SwapPair(String str) {
		char[]ch=str.toCharArray();
		
		for(int i=0; i<ch.length-1; i+=3) {
			char temp=ch[i];
			ch[i]=ch[i+1];
			ch[i+1]=temp;
		}
		return new String(ch);
	}

	public static void main(String[] args) {
		String str="abef";
		System.out.println(SwapPair(str));
		

	}

}
