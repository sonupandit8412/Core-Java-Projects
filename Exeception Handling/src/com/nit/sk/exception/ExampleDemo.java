package com.nit.sk.exception;

public class ExampleDemo {
	static void m1(int x)throws IllegalArgumentException {
if(x<=0){
throw new IllegalArgumentException("Don't pass - ve or zerro");
}
if (x%2!=0)
{
throw new IllegalStateException("Don't pass odd number");
}
throw new IllegalStateException("Dont pass odd number");
}
public static void main(String[] args) 
{
m1(2);
System.out.println("Hello World!");
}

}
