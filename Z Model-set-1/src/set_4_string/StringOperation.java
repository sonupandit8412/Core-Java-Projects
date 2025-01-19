package set_4_string;

public class StringOperation {

	public static void main(String[] args) {
		
		char[] ch= {'a','b','c','d'};
        String s1=new String(ch);
        System.out.println(s1);
        
        byte[] b= {100,101,102,103,124};
        String st=new String(b);
        System.out.println(st);
        
        String s3="  pooja  "; 
        String s="durga";
        
        System.out.println(s.charAt(3));
        s=s.concat(" software");
        System.out.println(s);
        System.out.println(s.equals("durga software"));
        System.out.println(s.equalsIgnoreCase("DUrga Software"));
        System.out.println(s.substring(4));
        System.out.println(s.substring(2, 12));
        System.out.println(s.length());
        System.out.println(s.replace("d", "s"));
        System.out.println(s.replaceAll("durga","sonu").strip());
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.println(s3.trim());
        System.out.println(s3.strip());
        System.out.println(s.indexOf("durga"));
        System.out.println(s.indexOf("s"));
        System.out.println(s.lastIndexOf('r'));
        System.out.println(s.toLowerCase()==s.toUpperCase());
        
        System.out.println("============StringBuffer===========");
        String str="Durga Software Soluction";
        
        StringBuffer sb=new StringBuffer();
        System.out.println(sb.capacity());
        StringBuffer sb1=new StringBuffer(str);
        System.out.println(sb1.capacity()+"  "+sb1.length());
        StringBuffer sb2=new StringBuffer("durga");
        System.out.println("capacity : "+sb2.capacity()+" length : "+sb2.length()+" charAt : "+sb2.charAt(2));
        sb2.append(" soft");
        sb2.append(" solution");
        sb2.append(" hyderabad ");
        sb2.append(false);
        sb2.append( " "+10);
        System.out.println(sb2);
        sb2.insert(1, "Naresh IT");
        System.out.println(sb2);
        sb2.delete(1, 10);
        System.out.println(sb2);
        sb2.deleteCharAt(22);
        System.out.println(sb2);
        sb2.replace(5, 10, s3.strip());
        System.out.println(sb2);
        sb2.ensureCapacity(1000);
        System.out.println(sb2.capacity());
        sb2.trimToSize();
        System.out.println(sb2.capacity());
        sb2.setLength(8);
        System.out.println(sb2);
        System.out.println(sb2.reverse());
        
        
        System.out.println("=========StringBuilder===========");
        StringBuilder sbo=new StringBuilder("Apana college");
        System.out.println(sbo);
        System.out.println(sbo.charAt(3));
        sbo.setCharAt(0, 'p');
        System.out.println(sbo);
        sbo.insert(0, 's');
        System.out.println(sbo);
        sbo.delete(1, 2);
        System.out.println(sbo);
        sbo.replace(0, 5, "sarda");
        System.out.println(sbo);
        
        
	}

}






















