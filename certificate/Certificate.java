package certificate;
import java.io.*;

public class Certificate
{
	
	public void cer(int mark,String str0,String str1,String str2)throws IOException
	{
		

		if(mark >=14)
		{    
	        System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");	
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");	
			System.out.println("===============================================================");
			System.out.println("\t\t  CERTIFICATE OF APPRICIATION\t\t\t						");
			System.out.println("\t...........GOVERNMENT POLYTECHNIC,KARAD...........\t			");
			System.out.println("===============================================================");
			System.out.println("Congratulations to 											");
			System.out.println("  "+str0+" "+str1+" "+str2+" for getting "+mark+"");
			System.out.println(" in the Apptitude test organized by 'Goverment Polytechnic Karad.'");
			System.out.println("   This certificate awarded for participation in Aptitude Test 	");
			System.out.println("  of Government Polytechnic Karad    							");
			System.out.println("																");
			System.out.println("---------------							---------------		");
			System.out.println("===============================================================");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");	
		    System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");
			System.out.println("																");	
		}
		else
		{
			
		System.out.println("==============================================");
		System.out.println("		Sorry!! you got                       ");
		System.out.println("		"+mark+"/20"+"						  ");
		System.out.println("       Please try again....");
		System.out.println("==============================================");
		}
	}
	
}