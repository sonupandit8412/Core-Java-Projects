package com.nit.inheritance;

public class Person {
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

















