package p1;

public class EmployeeAddress {
	public String StName,city;
	public int hNo,pinCode;
	public EmployeeAddress(int a,int b,String c,String d) {
		this.hNo=a;
		this.pinCode=b;
		this.StName=c;
		this.city=d;
	}
	public void getEmployeeAddress() {
		System.out.println("=====Employee Address=====");
		System.out.println("hNO    : "+hNo);
		System.out.println("pinCode: "+pinCode);
		System.out.println("StName : "+StName);
		System.out.println("city   : "+city);
	}
}
