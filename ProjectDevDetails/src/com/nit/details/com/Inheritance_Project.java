package com.nit.details.com;



class Person {
	//Static properties
    private static int eyes;
    private static int ears;
    private static int hands;
    private static int legs;
    
    //instance properties
    private String name;
    private double hight;
    private double weight;
    private Address address;
    
    static {
    	eyes=2;
    	ears=2;
    	hands=2;
    	legs=2;
    }
    public Person() {
    	System.out.println("person class is loded");
    }
    public static void setEyes(int eyes) {
    	Person.eyes=eyes;
    }
    public int getEyes() {
    	return eyes;
    }
    public static void setEars(int ears) {
    	Person.ears=ears;
    }
    public int getEars() {
    	return ears;
    }
    public static void setHands(int hands) {
    	Person.hands=hands;
    }
    public int getHands() {
    	return hands;
    }
    public static void setLegs(int legs) {
    	Person.legs=legs;
    }
    public int getLegs() {
    	return legs;
    }
    //instance properties
    public void setName(String name) {
    	this.name=name;
    }
    public String getName() {
    	return name;
    }
    public void setHight(double hight) {
    	this.hight=hight;
    }
    public double getHight() {
    	return hight;
    }
    public void setWeight(double weight) {
    	this.weight=weight;
    }
    public double getWeight() {
    	return weight;
    }
    public void setAddress(Address address) {
    	this.address=address;
    }
    public Address getAddress() {
    	return address;
    }
    
    //some business applications of person
    public void eat() {
    	System.out.println(name+" is eten food");
    }
    public void walk() {
    	System.out.println(name+" is walking on park");
    }
    public void sleep() {
    	System.out.println(name+" is sleeping on bad");
    }
    
	@Override
	public String toString() {
		return 	"\neyes: " + eyes+
				"\nears: " + ears + 
				"\nhands: " + hands +
				"\nlegs: " + legs+
				"\nname: " + name +
				"\nhight: " + hight +
				"\nweight: " + weight+
				"\nAddress: "+address;
				
	      }
    
    }

class Feculty extends Person {
   private static String company;
   private int eno;
   private String department;
   private double salary;
public static String getCompany() {
	return company;
}
public static void setCompany(String company) {
	Feculty.company = company;
}
public int getEno() {
	return eno;
}
public void setEno(int eno) {
	this.eno = eno;
}
public String getDepartment() {
	return department;
}
public void setDepartment(String department) {
	this.department = department;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
//faculty nature
public void Teach() {
	System.out.println(getName()+" is teaching:"+department+" course");
}
public void conducting() {
	System.out.println(getName()+" is codding:"+department+" Exam");
}
@Override
public String toString() {
	return  "\ncompany: "+company+
			"\neno: " + eno + 
			"\ndepartment: " + department + 
			"\nsalary: " + salary;
    }

}

class Student extends Person {
    private static String institute;
    private int sno;
    private String course;
    private double fee;
    
    static 
    {
   	 System.out.println("Student class is loded");
    }
    
    public Student() {
   	 System.out.println("student details are loded");
    }
    
	public String getInstitute() {
		return institute;
	}
	public void setInstitute(String institute) {
		Student.institute = institute;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getFee() {
		return fee;
	}
	public void setFee(double fee) {
		this.fee = fee;
	}
	//some baseness logic reading to the students behebiour
	public void listen() {
		System.out.println(getName()+" is listening the :"+course+" course");
	}
	public void read() {
		
		
		System.out.println(getName()+" is reading the :"+course+" notes");
	}
	public void write() {
		System.out.println(getName()+" is wrating the :"+course+" course");
	}
	public void replay() {
		System.out.println(getName()+" is replay the :"+course+" course");
	}
	@Override
	public String toString() {
		return super.toString()+
				"\ninstitute: " + institute +
				"\nsno: " + sno +
				"\ncourse: " + course + 
				"\nfee: " + fee;
	}  
}

class Address {
    private String city;
    private String village;
    
    
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getVillage() {
		return village;
	}
	public void setVillage(String village) {
		this.village = village;
	}
	@Override
	public String toString() {
		return "city: " + city +
				"\nvillage: " + village;
	}
	
}

public class Inheritance_Project extends Person{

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
		
		
		p.setAddress(address);
		address.setCity("Hyderabad");
		address.setVillage("Ameerpet");
		p.setName("BK");
		p.setHight(6);
		p.setWeight(80.0);
		System.out.println();
		System.out.println("===Persion Details===");
		System.out.println(p);
		
		f.setCompany("NIT");
		f.setEno(102);
		f.setDepartment("Core java");
		f.setSalary(999999);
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

