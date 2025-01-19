package file;
import java.io.*;
public class ExteranalizableDemo2 implements Serializable {

	String s;
	int i;
	int j;
	
    public ExteranalizableDemo2() {
	
    	System.out.println("public no-args Constructor");
    }
    
    public ExteranalizableDemo2(String s,int i,int j) {
    	this.s=s;
    	this.i=i;
    	this.j=j;
    }
    
    public void writeExternal(ObjectOutput out)throws IOException {
    	out.writeObject(s);
		out.writeInt(i);
    }
    
    public void readExternal(ObjectInput in) throws ClassNotFoundException, IOException {
    	s=(String)in.readObject();
    	i=in.readInt();
    }
    
	public static void main(String[] args)throws ClassNotFoundException, IOException {
	
		ExteranalizableDemo2 t1=new ExteranalizableDemo2("durga",10,20);
		
		FileOutputStream fos=new FileOutputStream("abc.ser");
		
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		
		oos.writeObject(t1);
		
		FileInputStream fis=new FileInputStream("abc.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		ExteranalizableDemo2 t2=(ExteranalizableDemo2)ois.readObject();
		
		System.out.println(t2.s+"...."+t2.i+"...."+t2.j);
	}
}
