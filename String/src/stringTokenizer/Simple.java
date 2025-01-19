package stringTokenizer;
import java.util.StringTokenizer;
class Simple2 {

	public static void main(String[] args) {
		StringTokenizer st=new StringTokenizer("My name is Sonu Kumar Pandit","  ");
        while(st.hasMoreTokens()) {
        	System.out.println(st.nextToken());
        }
	}
}

class Simple3{
	public static void main(String[]args) {
		StringTokenizer st=new StringTokenizer("My ,Name,is,Sonu,Kumar,Pandit");
		System.out.println(st.nextToken(","));
	}
}

class Simple {
	public static void main(String[]args) {
		StringTokenizer st=new StringTokenizer("DemonString method from StringTokenizer class"," ");
	
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
	
	}
}

class Simple1{
	public static void main(String[]args) {
		StringTokenizer st=new StringTokenizer("Hello EveryOne I am java Devloper"," ");
		
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
	}
}

class Simple5{
	public static void main(String[]args) {
		StringTokenizer st=new StringTokenizer("Hello everyone Have a nice day"," ");
		while(st.hasMoreTokens()) {
			System.out.println(st.nextElement());
		}
	}
}

class Simple4{
	public static void main(String[]args) {
		StringTokenizer st=new StringTokenizer("My name is sonu Kumar"," ");
		while(st.hasMoreTokens()) {
			System.out.println(st.nextElement());
		}
	}
}
class Simple6{
	public static void main(String[]args) {
		
		String s="My Name Is Sonu Kumar Pandit";
		StringTokenizer st=new StringTokenizer(s);
		
		//print next Tokens
		System.out.println("Count tokens is: "+st.countTokens());
	}
}









