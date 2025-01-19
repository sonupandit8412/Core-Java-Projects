package inheritance;

class Bike {
    String bikeNumber;
    String bikeName;
    int modalNumber;
    String engineName;
    
    public void getBike() {
    	System.out.println("BikeNumber: "+bikeNumber);
    	System.out.println("BikeName: "+bikeName);
    	System.out.println("ModelNumber: "+modalNumber);
    	System.out.println("EngineNme: "+engineName);
    }
    void engineStart() {
    	System.out.println(bikeName+" Engine is started");
    }
    void move() {
    	System.out.println(bikeName+" Bike is moving");
    }
    void engineStop() {
    	System.out.println(bikeName+" Engine is stoped");
    	
    }
}

class Students{
	int sno;
	String sname;
	String course;
	double fee;
	
	public void getStudent() {
		System.out.println("Sno: "+sno);
		System.out.println("Sname: "+sname);
		System.out.println("Courses: "+course);
		System.out.println("Fee: "+fee);
	}
	void goingToCollegeBy(Bike b) {
		System.out.println(this.sname+" is going to college by "+b.bikeName);
	}
}

public class Parent{
	public static void main(String[]args) {
	//buying bike(creating bike object)
	Bike pulser=new Bike();
	pulser.bikeNumber="8192";
	pulser.bikeName="Pulser 180";
	pulser.modalNumber=2007;
	pulser.engineName="443322";
	pulser.getBike();
	System.out.println();
	
	//creating student object
	Students hk=new Students();
	hk.sno=1;
	hk.sname="Hari krishana";
	hk.course="java";
	hk.fee=2500;
	hk.getStudent();
	System.out.println();
	
	pulser.engineStart();
	pulser.move();
	pulser.engineStop();
	System.out.println();
	hk.goingToCollegeBy(pulser);
  }
}
















