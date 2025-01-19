package file;
import java.io.*;
public class BufferWritterDemo {

	public static void main(String[] args)throws IOException {
		FileWriter fw=new FileWriter("aaa.txt");
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write(100);
		bw.newLine();
		char[] ch= {'a','b','c','d'};
		bw.write(ch);
        bw.newLine();
        bw.write("durga");
        bw.newLine();
        bw.write("Software Solution");
        bw.flush();
        bw.close();
	}

}
