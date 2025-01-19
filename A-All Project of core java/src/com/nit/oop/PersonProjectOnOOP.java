package com.nit.oop;

import java.util.Scanner;

//Person.java
class Person {
	//Static properties
    private static int eyes;
    private static int ears;
    private static int hands;
    private static int legs;
    
    //instance properties
    private String name;
    private String bp;
    private double weight;
    private Address address;
    
    static {
    	eyes=2;
    	ears=2;
    	hands=2;
    	legs=2;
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
    public void setBp(String bp) {
    	this.bp=bp;
    }
    public String getHight() {
    	return bp;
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
		return 	"\neyes      : " + eyes+
				"\nears      : " + ears + 
				"\nhands     : " + hands +
				"\nlegs      : " + legs+
				"\nname      : " + name +
				"\nBp        : " + bp +
				"\nweight    : " + weight+
				"\nAddress   : "+address;
				
	      }
    }

//Docter.java
class Docter extends Person {
	
	  private static String Hospital;
	  private String docter;
	  private int regno;
	  private String department;
	  private double fee;
	
	   
	   
	public static String getHospital() {
		return Hospital;
	}
	public static void setHospital(String hospital) {
		Hospital = hospital;
	}
	public String getDocter() {
		return docter;
	}
	public void setDocter(String docter) {
		this.docter = docter;
	}
	public int getRegno() {
		return regno;
	}
	public void setRegno(int regno) {
		this.regno = regno;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getFee() {
		return fee;
	}
	public void setFee(double fee) {
		this.fee = fee;
	}
	//faculty nature
	public void Teach() {
		System.out.println(getName()+" is checking patient of "+department+" now");
	}
	public void conducting() {
		System.out.println(getName()+" will conduct "+department+" training");
	}
	@Override
	public String toString() {
		return  "\nHospital Name : "+Hospital+
				"\nDocter Name   : " + docter + 
				"\nReg Noumber   : " + regno + 
				"\nDepartment    : "+department+
				"\nsalary        : " + fee;
	    }

	}

//Student.java
class Patient extends Person {
	    private static String Hospital;
	    private int sno;
	    private String rx;
	    private double fee;
	    
	   
	   
	    
		public static String getHospital() {
			return Hospital;
		}

		public static void setHospital(String hospital) {
			Hospital = hospital;
		}

		public int getSno() {
			return sno;
		}

		public void setSno(int sno) {
			this.sno = sno;
		}

		public String getRx() {
			return rx;
		}

		public void setRx(String rx) {
			this.rx = rx;
		}

		public double getFee() {
			return fee;
		}

		public void setFee(double fee) {
			this.fee = fee;
		}


		//some baseness logic reading to the students behebiour
		public void listen() {
			System.out.println(getName()+" is in the :"+Hospital+" today");
		}
		public void read() {
			
			
			System.out.println(getName()+" is reading the COVID-19  guidlines");
		}
		public void write() {
			System.out.println(getName()+" is wrating the later");
		}
		public void replay() {
			System.out.println(getName()+" is replay the sbpot "+rx);
		}
		@Override
		public String toString() {
			return super.toString()+
					"\nHospital  : " + Hospital +
					"\nsno       : " + sno +
					"\nRX        : " + rx + 
					"\nfee       : " + fee;
		}  
	}

//Address.java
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
			return "\ncity      : " + city +
					"\nvillage   : " + village;
		}
		
	}

//PersonProjectOnOOP.java
public class PersonProjectOnOOP extends Person{

	public static void main(String[] args) {
		Person p=new Person();
		Patient s=new Patient();
		Docter f=new Docter();
		Address address=new Address();
        
		Scanner sc=new Scanner(System.in);
		
		//intilization Patient object
		System.out.println("Enter the patient name");
		String name=sc.nextLine();
		s.setName(name);
		System.out.println("Enter the patient BP");
		String bp=sc.nextLine();
		s.setBp(bp);
		System.out.println("Enter the patient Waight");
		Double waight=sc.nextDouble();
		s.setWeight(waight);
		s.setHospital("Gov.Hospital Sr nager");
		sc.nextLine();
		System.out.println("Enter the SNO");
		int sno=sc.nextInt();
		s.setSno(sno);
//		System.out.println("Enter the problem rx");
//		String rx=sc.nextLine();
		s.setRx("Fever and caugh");
		sc.nextLine();
		System.out.println("Enter the Cunsultent fee");
		Double fee=sc.nextDouble();
		s.setFee(fee);
		s.setAddress(address);
//		System.out.println("Enter the patient City");
//		String city=sc.nextLine();
		s.getAddress().setCity("Hyderabad");
		sc.nextLine();
		System.out.println("Enter the patient Home");
		String home=sc.nextLine();
		s.getAddress().setVillage(home);
		System.out.println();
		System.out.println("===Patient Details===");
		System.out.println(s);
		
		
		
		f.setHospital("Gov.Hospital Sr nager");
		f.setDocter("Dr.L.B.Chaudhary");
		f.setRegno(100859);
		f.setDepartment("Genral Physicen");
		f.setFee(50000);
		System.out.println();
		System.out.println("===Docter details===");
		System.out.println(f);
		
		System.out.println();
		System.out.println("===Docter Buseness activity===\n");
		f.setName("Dr.L.B.Chaudhary");
		f.Teach();
		f.conducting();
		f.eat();
		f.walk();
		f.sleep();
		
		System.out.println("\n===Patient Buseness Activity===\n");
		s.eat();
		s.sleep();
		s.walk();
		s.listen();
		s.replay();
		s.write();
		s.read();
	}

}

