package com.test;


public class OnlineTest extends Thread{

	 public void foo() 
	    {
	        assert false; /* Line 5 */
	        assert false; /* Line 6 */
	    } 
	    public void bar()
	    {
	        while(true)
	        {
	            assert false; /* Line 12 */
	        } 
	     //   assert false;  /* Line 14 */
	    } 
public static void main(String[] args) {
	
   }
}
