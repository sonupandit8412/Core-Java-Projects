package string_Buffer_Builder;

public class WrapperClasses {

	public static void main(String[] args) {
		Integer I1=new Integer(10);
		Integer I2=new Integer("10");
		System.out.println(I1);
		System.out.println(I2);
		
		System.out.println("-----------");
		
		Double D1=new Double(10.5);
		Double D2=new Double("10.5");
		System.out.println(D1);
		System.out.println(D2);
		
		System.out.println("-----------");
		
		Float F1=new Float(10.5F);
		Float F2=new Float("10.5F");
		Float F3=new Float(10.5F);
		Float F4=new Float("10.5");
		System.out.println(F1+"\n"+F2+"\n"+F3+"\n"+F4);
		
		
		System.out.println("-----------");
		
		Character ch1=new Character('a');
		//Character ch2=new Character("a");
		System.out.println(ch1);
		
		System.out.println("-----------");
		
		Boolean B1=new Boolean(true);
		Boolean B2=new Boolean(false);
		Boolean B3=new Boolean("True");
		Boolean B4=new Boolean("durga");
		Boolean B5=new Boolean("trUe");
		System.out.println(B1);
		System.out.println(B2+"\n"+B3+"\n"+B4+"\n"+B5);
		
		System.out.println("-----------");
		
		Boolean B6=new Boolean("yas");
		Boolean B7=new Boolean("no");
		System.out.println(B6+"\n"+B7);
		System.out.println(B6.equals(B7));
		
		System.out.println("-----------");

		
	}

}
