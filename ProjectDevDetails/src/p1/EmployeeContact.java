package p1;

public class EmployeeContact {
	public String mId;
	public long mobNo;
	public EmployeeContact(String a,long b) {
		this.mId=a;
		this.mobNo=b;
	}
	public void getEmployeeContact() {
		 System.out.println("=====Employee Contact=====");
		 System.out.println("mId  : "+mId);
		 System.out.println("mobNo: "+mobNo);
	}
}
