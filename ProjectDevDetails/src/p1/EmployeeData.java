package p1;

public class EmployeeData {
   public String eName,eID,eDesg;
   public EmployeeData(String a,String b,String c) {
	   this.eName=a;
	   this.eID=b;
	   this.eDesg=c;
   }
   public void getEmployeeData() {
	   System.out.println("====Employee Data====");
	   System.out.println("eName: "+eName);
	   System.out.println("eID  : "+eID);
	   System.out.println("eDesg: "+eDesg);
   }
}
 


 
 
 
 
 
 
 
 