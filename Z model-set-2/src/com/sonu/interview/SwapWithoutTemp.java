package com.sonu.interview;

public class SwapWithoutTemp {  
	
    public static void main(String args[]) {  
        String x = "Sonu";  
        String y = "Pandit";  
        
        
        System.out.println("Before swap String : " + x + "  " + y);  
        x = x + y;  
        y = x.substring(0, x.length() - y.length());  
        x = x.substring(y.length());  
        System.out.println("After swap String  : " + x + "  " + y);  
    }  
}  
/* OUTOUT:-
Before swap String : Sonu  Pandit
After swap String  : Pandit  Sonu
*/
