package encapsulation;

class Bike{
	String bikeNumber;
	String bikeName;
	int modelNumber;
	String engineNumber;
	
	void engineStart() {}
	void move() {}
	void engineStope() {}
}
class Student{
	int sno;
	String sname;
	String courses;
	double fee;
	
	void goingToCollegeBy(Bike b) {
		System.out.println(this.sname+" is going to college by "+b.bikeName+"bike");
		
	}
}

public class parent {
	//buing bike(creating bike object)
	Bike pulser=new Bike();
	//pulser.bikeNumber="8192";
   // pulser.bikeName="pluser 180";
}













