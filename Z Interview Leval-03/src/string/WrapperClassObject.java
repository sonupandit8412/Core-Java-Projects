package string;

public class WrapperClassObject {

	public static void main(String[] args) {
		
		//ParseXxx():- we can used parseXxx() to convert String to primitive
		//String to primitive
		System.out.println("=====ParseXxx()======");
		int i=Integer.parseInt("10");
		double d=Double.parseDouble("10.5");
		boolean b=Boolean.parseBoolean("true");
		System.out.println("int     : "+i);
		System.out.println("double  : "+d);
		System.out.println("boolean : "+b);
		System.out.println("======toString()=====");
		
		//toString():- we can used toString() to convert Wrapper Object are primitive to String; 
		//Wrapper to string
		String s1=Integer.toString(10);
		String s2=Boolean.toString(true);
		String s3=Character.toString('a');
		System.out.println("Integer   : "+s1+2);
		System.out.println("Boolean   : "+s2);
		System.out.println("Character : "+s3);
		Integer I3=new Integer(10);
		String s=I3.toString();
		System.out.println("String    : "+s);
		System.out.println(I3);
		
		System.out.println("======valueOf()======");
		
		//ValueOf():- we can used value of methods to create wrapper 
		                          //object for the given primitive or string.
		//primitive/string to Wrapper Object
		Integer I1=Integer.valueOf("10");
		Integer I2=Integer.valueOf(10);
		Character ch=Character.valueOf('a');
		Double d1=Double.valueOf("10.5");
		Boolean b1=Boolean.valueOf("durga");
		System.out.println(I1);
		System.out.println(I2+1);
		System.out.println(ch);
		System.out.println(d1);
		System.out.println(b1);
		System.out.println("=====xxxValue()======");
		
		//xxxValue():- we can used xxxValue() to get primitive for the given wrapper Object 
		//Wrapper to primitive
		Integer I=new Integer(130);
		System.out.println(I.byteValue());
		System.out.println(I.shortValue());
		System.out.println(I.intValue());
		System.out.println(I.longValue());
		System.out.println(I.floatValue());
		System.out.println(I.doubleValue());
		
		//charValue():- charector class contains char value method to get 
		                                //char primitive for the given charector object
		Character ch1=new Character('a');
		System.out.println(ch1.charValue());
		Boolean bo1=new Boolean("durga");
		System.out.println(bo1.booleanValue());
		
	}
}
