package inheritance;

public class test {

	public static void main(String[] args) {
		Person p1=new Person();
	    Student s=new Student();
	    Address a=new Address();
		System.out.println(p1);
		p1.setName("sachin");
		p1.setHight(5.5);
		p1.setWeight(78);
		s.setSno(10);
		s.setCourse("JAVA");
		s.setFee(2500);
		a.setCity("Hyderabad");
		a.getVillage("Ameerpet");
		System.out.println(p1.getName());
		System.out.println(p1.getHight());
		System.out.println(p1.getWeight());
		System.out.println(a.getCity());
		System.out.println(a.getVillage());
		
      System.out.println(p1);
      System.out.println(s);
      System.out.println(a);
	}
}
