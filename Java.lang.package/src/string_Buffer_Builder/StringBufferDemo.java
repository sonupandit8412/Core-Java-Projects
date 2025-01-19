package string_Buffer_Builder;

public class StringBufferDemo {

	public static void main(String[] args) {
		StringBuffer sb1=new StringBuffer("DurgaShoft");
		System.out.println(sb1.capacity());
		
		StringBuffer sb=new StringBuffer();
		System.out.println(sb.capacity());
		sb.append("abcdshsjdkflcmop");
		System.out.println(sb);
		System.out.println(sb.capacity());
		sb.append("q");
		System.out.println(sb.capacity());
		System.out.println("durga");
		System.out.println(sb.capacity());
		sb.ensureCapacity(100);
		System.out.println(sb.capacity());
		
		System.out.println("-----------");
		
		sb.setLength(8);
		System.out.println(sb);
		
		System.out.println("-----------");
		
		sb.insert(2, "OOO");
		System.out.println(sb);
		
		System.out.println("-----------");

		StringBuffer s=new StringBuffer();
		s.append("Durga").append("Software").append("Solution").
		insert(2,"XYZ").reverse().delete(2, 10);
		
		System.out.println(s);
	}

}
