package loop;

public class LoopDemo {

	public static void main(String[] args) {
     String s1="sonu";
    
     String s2=" Kumar";
     String s5="sonu";
     System.out.println(s1==s5);
     System.out.println(s1.equals(s5));
     
     String s3=s1+s2;
     System.out.println(s3+"    \nconcate :- "+s1.concat(s2));
     
     //replace
     System.out.println(s3.replace("sonu", "pooja"));
     
     //trim
     String p="    Pooja     ";
     System.out.println(p.trim());
     
     String r="Raaju";
     System.out.println(r.indexOf('j'));
     
     System.out.println(r.charAt(1)+""+r.charAt(0)+""+r.substring(2));
     
     StringBuilder sb=new StringBuilder(s3);
     System.out.println(sb.capacity());
     
     String s6=new String("Rama");
     String s7=new String("Rama");
     System.out.println(s6==s7);
     System.out.println(s6.equals(s7));
     //s1.concat("pandit");
     s1=s1.concat(" Student");
     System.out.println(s1);
   }
}