package newOperater_Constructor;

class Person {
    String name;
    int age;
   
    
    public Person(String name,int age) {
    	this.name=name;
    	this.age=age;
    }
    
}   
public class Student_Ext extends Person{
	    int rollno;
	    int marks;
	    
	    Student_Ext(String name,int age,int rollno,int marks){
	    	super(name,age);
	    	this.rollno=rollno;
	    	this.marks=marks;
	    }
	    public String toString() {
	    	return 
	    			"Name: "+name+
	    			"\nAge: "+age+
	    			"\nRollno: "+rollno+
	    			"\nMarks: "+marks;
	    }
	    
    
    
	public static void main(String[] args) {
		Student_Ext s=new Student_Ext("Durga",48,101,90);
        System.out.println(s);
	}

}
