package newOperater_Constructor;

public class Students {
	private String clg;
	private String name;
	private int rollno;
	private String branch;
	private String course;
	private double fee;
	
	
	public String getClg() {
		return clg;
	}


	public void setClg(String clg) {
		this.clg = clg;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getRollno() {
		return rollno;
	}


	public void setRollno(int rollno) {
		this.rollno = rollno;
	}


	public String getBranch() {
		return branch;
	}


	public void setBranch(String branch) {
		this.branch = branch;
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


	public String toString() {
		return  "Collage: "+clg+
				"\nName: "+name+
				"\nRollno: "+rollno+
				"\nBranch: "+branch+
				"\nCourse: "+course+
				"\nFee: "+fee;
	}
}
