package newOperater_Constructor;

public class Text_Student {

	public static void main(String[] args) {
		Students s=new Students();
		s.setClg("NIT");
		s.setName("HK");
		s.setRollno(101);
		s.setBranch("CS");
		s.setCourse("JAVA");
		s.setFee(2500);
		System.out.println();
		System.out.println("=Frist Student Details=");
		System.out.println(s);
		
		
		Students s1=new Students();
		s1.setClg("PCST");
		s1.setName("SONU KUMAR");
		s1.setRollno(102);
		s1.setBranch("ME");
		s1.setCourse("ORACLE");
		s1.setFee(2000);
		System.out.println();
		System.out.println("=Second Student Details=");
		System.out.println(s1);
		
		Students s2=new Students();
		s2.setClg("IES");
		s2.setName("Sajid maqbool");
		s2.setRollno(103);
		s2.setBranch("EC");
		s2.setCourse("PYTHON");
		s2.setFee(4000);
		System.out.println();
		System.out.println("=Third Student Details=");
		System.out.println(s2);
		
		Students s3=new Students();
		s3.setClg("TIT");
		s3.setName("Abhay Yadv");
		s3.setRollno(104);
		s3.setBranch("EX");
		s3.setCourse("Selenium");
		s3.setFee(6000);
		System.out.println();
		System.out.println("=Forth Student Details=");
		System.out.println(s3);
		
		
		System.out.println();
		System.out.println("==This details is Student_Ext class==");
			Student_Ext st=new Student_Ext("Durga",48,101,90);
	        System.out.println(st);
		
        
		
	}

	
}
