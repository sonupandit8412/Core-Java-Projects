package file;

import java.io.*;


class Dog1 implements Serializable{
	private static final long serialVersionUID=1L;
	int i=10;
	int j=20;
}

public class Sender {

	public static void main(String[] args)throws Exception {
		Dog1 d1=new Dog1();
		FileOutputStream fos=new FileOutputStream("abc.ser");
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        oos.writeObject(d1);
        
        System.out.println(d1.i+"...."+d1.j);
		
	}

}











