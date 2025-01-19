package com.testing;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

public class PdfToByte {
	
	
	

	public static void main(String[] args) throws Exception {
		
		
		
		byte[] input_file = Files.readAllBytes(Paths.get("D:\\ADR\\pdf.pdf"));
	    byte[] encodedBytes = Base64.getEncoder().encode(input_file);

	    String pdfInBase64 = new String(encodedBytes);
	    String originalString = new String(Base64.getDecoder().decode(encodedBytes));

	    System.out.println("originalString : " + originalString);

	    FileOutputStream fos = new FileOutputStream("D:\\ADR\\newtest.txt");
	    fos.write(originalString.getBytes());
	    fos.flush();
	    fos.close();
          
	}

	
}
