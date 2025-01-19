package string_Buffer_Builder;

public class Utality_Methods {

	public static void main(String[] args) {
		Integer I=Integer.valueOf("10");
		Double D=Double.valueOf("10.5");
		Boolean B=Boolean.valueOf("Durga");
		
		System.out.println(I+"\n"+D+"\n"+B);
		
		System.out.println("-------");
		
		Integer I1=Integer.valueOf("1000",2);
		System.out.println(I1);//8
		
		Integer I2=Integer.valueOf("101",4);
		System.out.println(I2);//26
		
		System.out.println("-------");
		
		Integer I3=new Integer(130);
		System.out.println(I3.byteValue());
		System.out.println(I3.shortValue()+"\n"+I3.intValue()+
				"\n"+I3.longValue()+"\n"+I3.floatValue()+"\n"+
				I3.doubleValue());
		
		System.out.println("-------");
		
		Character ch=new Character('a');
		char c=ch.charValue();
		System.out.println(c);
		
		Boolean B1=Boolean.valueOf("Durga");
		boolean b=B1.booleanValue();
		System.out.println(b);
		
		System.out.println("-------");
		
		int i=Integer.parseInt("10");
		boolean b1=Boolean.parseBoolean("true");
		System.out.println(i+"\n"+b);
		
		int i1=Integer.parseInt("1111",2);
		System.out.println(i1);
		
		System.out.println("-------");
		
		Integer I4=new Integer(10);
		String s=I4.toString();
		System.out.println(s);
		
		System.out.println("-------");
		
		String s1=Integer.toBinaryString(10);
		String s2=Integer.toOctalString(10);
		String s3=Integer.toHexString(10);
        System.out.println(s1+"\n"+s2+"\n"+s3);	

	}
}





















