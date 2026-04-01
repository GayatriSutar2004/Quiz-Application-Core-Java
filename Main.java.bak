import computer.Qc;
import civil.*;
import instrumentation.*;
import electrical.*;
import mechanical.*;
import electronic.*;
import certificate.*;
import java.util.*;
import java.io.*;

 class Instructions
{
      public void instruct()
	  {
		  System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		  System.out.println(" 		   Instructions must be followed                      ");
		  System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		  System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		  System.out.println(" 1.This is the MCQ test with 20 questions");
		  System.out.println(" 2.Enter choices between 1 to 4 ");
		  System.out.println(" 3.For certification you need minimum 14 marks ");
		  System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		  System.out.println(" Test is loading..... ");
	  }
}
public class Main extends Thread
{
	public static void main(String args[])throws IOException
	
	{
		Instructions i = new Instructions();
		String []nm=new String [3];
		int k=0,ch,choice=0;
		Scanner sc=new Scanner(System.in);
		
		i.instruct();
		try{ sleep(4000);}catch(Exception e){}
		
		//Customer details:-
		System.out.println("Please enter your details:");
		System.out.print("Enter your first name:");
		nm[k]=sc.next();
		k++;
		System.out.print("\nEnter your middle name:");
		nm[k]=sc.next();
		k++;
		System.out.print("\nEnter your last name:");
		nm[k]=sc.next();
		
		/*Qc-computer class nm		Qc1-civil class nm*/
		/*Qc2- instrumentation class	nm	Qc3-electrical class nm
		Q4=electronic class nm					Qc5 =mechanical class nm*/
		
		Qc n=new Qc();
		Qc1 n1=new Qc1();
		Qc2 n2=new Qc2();
		Qc3 n3=new Qc3();
		Qc4 n4=new Qc4();
		Qc5 n5=new Qc5();
		Certificate c1=new Certificate();
		try{sleep(500);} catch(Exception e){}
		 
		do
		{
			System.out.println("=============================================================================");
			System.out.println("\n\nEnter the number of department/branch out of the following :-");
			System.out.print("1.Computer \n2.Civil \n3.Instrumentation \n4.Electrical \n5.Electronics \n6.Mechanical \n0.Exit \n\nPlease enter your choice:");
			//System.out.pritnln("NOTE: '' ");
		
			ch=sc.nextInt();
			int score,s1;
				switch(ch)
				{
					case 1:score=n.qc();
							try{sleep(2000);} catch(Exception e){}
							c1.cer(score,nm[0],nm[1],nm[2]);
							System.out.println(".........End Test..........");
							break;
					case 2:	
							s1=n1.qc1();
							try{sleep(2000);} catch(Exception e){}
							c1.cer(s1,nm[0],nm[1],nm[2]);
							System.out.println(".........End Test..........");
							break;
					case 3:score=n2.qc2();
							try{sleep(2000);} catch(Exception e){}
							c1.cer(score,nm[0],nm[1],nm[2]);
							System.out.println(".........End Test..........");
						 	break;
					case 4:score=n3.qc3();
							try{sleep(2000);} catch(Exception e){}
							c1.cer(score,nm[0],nm[1],nm[2]);
							System.out.println(".........End Test..........");
							break;
			
					case 5:score=n4.qc4();
							try{sleep(2000);} catch(Exception e){}
							c1.cer(score,nm[0],nm[1],nm[2]);
							System.out.println(".........End Test..........");
							break;
			
					case 6:int p=19;
							n5.qc5();
							try{sleep(2000);} catch(Exception e){}
							c1.cer(p,nm[0],nm[1],nm[2]);
							break;
			
			
				}
				System.out.println("Would you like to solve this test again (yes=1, no=0)?");
				choice=sc.nextInt();
		}while(choice!=0);
		if (choice==0)
		{
				System.out.println("Thank you for using this software..!!");
				
    	}
	
}
}