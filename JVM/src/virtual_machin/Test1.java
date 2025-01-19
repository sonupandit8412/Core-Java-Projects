package virtual_machin;

import java.lang.reflect.Method;

class Student1{
	    
	public String getName() {
		return null;
	}
	public int getMarks() {
		return 10;
	}
	
    }

public class Test1 {

	public static void main(String[] args)throws Exception {
		int count=0;
		Class c=Class.forName("Student1");
		Method []m=c.getDeclaredMethods();
		
		for(Method m1:m) {
			count ++;
			System.out.println(m1.getName());
		}
		System.out.println("The number of Methods:"+count);

	}

}
