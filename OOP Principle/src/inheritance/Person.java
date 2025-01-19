package inheritance;

public class Person {
	 //static properties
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
 //    public Person() {
    	 
//     }
     public static void setEyes(int eyes) {
    	 Person.eyes=eyes;
     }
     public int getEye() {
    	 return eyes;
     }
     public static void setEars(int ears) {
    	 Person.ears=ears;
     }
     public static int getEars() {
    	 return ears;
     }
     public static void setHands(int hands) {
    	 Person.hands=hands;
     }
     public static int getHands() {
    	 return hands;
     }
     public static void setLegs(int legs) {
    	 Person.legs=legs;
     }
     //--------------------------------------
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
 
     public String toString() {
    	 return  "eyes\t:"+eyes+"\n\"+"+
    			 "ears\t:"+ears+"\n\"+"+
    			 "hands\t:"+hands+"\n\"+"+
    			 "lags\t:"+legs+"\n\"+"+
    			 "name\t:"+name+"\n\"+"+
    			 "hight\t:"+hight+"\n\"+"+
    			 "weight\t:"+weight+"\n\"+"+
    			 "Address\t:"+address;
    			 
    	         
    			 		
     }  			 		
     
}











