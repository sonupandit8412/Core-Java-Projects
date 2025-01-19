package set_5_exception;

public class TypeConversion {

	public static void main(String[] args) {
		System.out.println("=======Char to...======");
		int i1=10;
		byte b1=(byte)i1;
		System.out.println("Byte : "+b1);
		
		byte b2=120;
		int in2=b2;
		System.out.println("int : "+in2);
		
		float f1=b2;
		System.out.println("float : "+f1);
		
		double d1=b2;
		System.out.println("double : "+d1);
		
		short s1=b2;
		System.out.println("sort : "+s1);
		
		char ch1=(char)b2;
		System.out.println("char : "+ch1);
		
		System.out.println("=========int to...=====");
		i1=97;
		byte b3=(byte)i1;
		System.out.println("byte : "+b3);
		
		short s2=(short)i1;
		System.out.println("short : "+s2);
		
		long l2=i1;
		System.out.println("long : "+l2);
		
		float f2=i1;
		System.out.println("float : "+f2);
		
		double d2=i1;
		System.out.println("double : "+d2);
		
		char ch2=(char)i1;
		System.out.println("char : "+ch2);
		
		System.out.println("========char to ...======");
		char ch3='A';
		int i2=ch3;
		System.out.println("int : "+i2);
		
		short s3=(short)ch3;
		System.out.println("short : "+s3);
        
		byte b4=(byte)ch3;
		System.out.println("byte : "+b4);
		
		long l3=ch3;
		System.out.println("Char : "+l3);
		
		System.out.println("===double & float to int===");
		double dd=1524.801;
		float ff=1245f;
		int a1=(int)dd;
		int a2=(int)ff;
		System.out.println("double : "+dd+"    "+a1);
		System.out.println("float  : "+ff+"      "+a2);
		
		System.out.println("=============MIX===========");
		int a=10;
		short st=(short)(byte)(long)(float)(double)a;
		System.out.println(st);
		
		
	}
     
}    

















