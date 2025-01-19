package file;
import java.io.*;
public class BufferReadDemo {

	public static void main(String[] args)throws IOException {
		FileReader fr=new FileReader("abc.txt");
		BufferedReader br=new BufferedReader(fr);
		String line=br.readLine(); 
		while(line !=null) {
			System.out.println(line);
			line =br.readLine();
		}
		br.close();
	} 
}
