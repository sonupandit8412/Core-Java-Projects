package com.nit.result;

import java.util.Scanner;
public class StudentResult{
	
     public static void main(String[] args)
         {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Student Name:");
        String sName=s.nextLine();
        System.out.println("Enter Student Rollno:");
        String sRollno=s.nextLine();
        System.out.println("Enter Student Branch:");
        String sBranch=s.nextLine();
        System.out.println("Enter Student six Subjects Marks:");
        int s1Mk=s.nextInt();
        int s2Mk=s.nextInt();
        int s3Mk=s.nextInt();
        int s4Mk=s.nextInt();
        int s5Mk=s.nextInt();
        int s6Mk=s.nextInt();

       if(s1Mk>=0 &&s1Mk<=100 && s2Mk>=0 &&s2Mk<=100 && s3Mk>=0 &&s3Mk<=100 && s4Mk>=0 &&s4Mk<=100
             && s5Mk>=0 &&s5Mk<=100 && s6Mk>=0 &&s6Mk<=100 )
             {
             if(s1Mk<35 || s6Mk<35 || s3Mk<35 || s4Mk<35 || s5Mk<35 || s2Mk<35 )
                                        System.out.println("Failed");
              else
             {
     double totMarks=s1Mk+s2Mk+s3Mk+s4Mk+s5Mk+s5Mk+s6Mk;
      double percent=totMarks/600*100;
      System.out.println("Student Name:"+sName);
      System.out.println("Student RollNo:"+sRollno);
      System.out.println("Student Branch:"+sBranch);
      System.out.println("Student Total Marks:"+totMarks);
      System.out.println("Student percentage:"+percent);
      if(percent>=70 &&percent<=100)
     System.out.println("Distinction ");
else
       if(percent>=60 && percent<=70)
         System.out.println("FirstClass");
    else
       if(percent>=50 && percent<=60)
                        System.out.println("SecondClass");
                else
                 if(percent>=35 && percent<=50)
                   System.out.println("ThirdClass");
                else
                 System.out.println(" Fail ");
                }
        }

 else
{
        System.out.println("invalid ");
        }
}
}
