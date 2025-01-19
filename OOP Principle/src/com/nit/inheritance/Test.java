package com.nit.inheritance;

public class Test extends Person{

	public static void main(String[] args) {
		Person p=new Person();
		Student s=new Student();
		Feculty f=new Feculty();
		Address address=new Address();
        
		//intilization student object
		
		s.setName("Sonu kumar");
		s.setHight(5.6);
		s.setWeight(70.00);
		s.setInstitute("Naresh it");
		s.setSno(101);
		s.setCourse("core java");
		s.setFee(2500);
		s.setAddress(address);
		s.getAddress().setCity("Siwan");
		s.getAddress().setVillage("Patedhi");
		System.out.println();
		System.out.println("===Student Details===");
		System.out.println(s);
		System.out.println();
		
		f.setCompany("NIT");
		f.setEno(102);
		f.setDepartment("Core java");
		f.setSalary(999999);
		f.setAddress(address);
		address.setCity("Hyderabad");
		address.setVillage("Ameerpet");
		f.setName("BK");
		f.setHight(6);
		f.setWeight(80.0);
		System.out.println();
		System.out.println("===feculty details===");
		System.out.println(f);
		
		System.out.println();
		System.out.println("===feculty byseness activity===");
		f.setName("HK");
		f.Teach();
		f.conducting();
		f.eat();
		f.walk();
		f.sleep();
		
		System.out.println();
		System.out.println("===Student Buseness Activity===");
		s.eat();
		s.sleep();
		s.walk();
		s.listen();
		s.replay();
		s.write();
		s.read();
	}

}
