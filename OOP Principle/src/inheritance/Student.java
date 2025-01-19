package inheritance;

public class Student extends Person {
    private static String institute;
    private int sno;
    private String course;
    private double fee;
	public static String getInstitute() {
		return institute;
	}
	public static void setInstitute(String institute) {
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
	@Override
	public String toString() {
		return "sno:" + sno + "\ncourse:" + course + "\nfee:" + fee;
	}
	
	
				
	}
    
    

