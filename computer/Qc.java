package computer;
import java.util.*;
public class Qc extends Thread
{
	public int qc()
	{
		int []ans= new int [20];
		int scr=0,j=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("\n\n\n==============ALL THE BEST==============\n\n\n ");
		System.out.print("\nQ.1. Which is the part of the computer system that one can physically touch?\n");
		System.out.print("1. data\n");
		System.out.print("2. operating systems\n");
		System.out.print("3. hardware\n");
		System.out.print("4. software\n");
		System.out.print("Ans:");
		try
		{
				ans[j]=sc.nextInt();
				if(ans[j]<=0||ans[j]>=5)
				{
					j=0;
					System.out.println("\n\n\n Invalid choice please renter your choice\n");
					System.out.print("Ans:");
					ans[j]=sc.nextInt();	
				}
		}
				catch(Exception e){	}

			if(ans[j]==3)
			{
				scr=scr+1;
			}
			j++;
		
		//----------------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.2.What is the name Supercomputer made by Indian scientist? \n");
		System.out.print("1. Param\n");
		System.out.print("2. Compq102\n");
		System.out.print("3. Supernova\n");
		System.out.print("4. CRAY YMP\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==1)
		{
				scr=scr+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.3 What is Linux \n");
		System.out.print("1. Operating system\n");
		System.out.print("2. Hardware\n");
		System.out.print("3. Place name\n");
		System.out.print("4. Just a computer component\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==1)
		{
				scr=scr+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.4 Which language a computer can understand\n");
		System.out.print("1. Binary\n");
		System.out.print("2. English\n");
		System.out.print("3. French\n");
		System.out.print("4. All of the above\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==1)
		{
				scr=scr+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.5  Which of the following is an example of non-volatile memory? \n");
		System.out.print("1. Cache memory\n");
		System.out.print("2. RAM\n");
		System.out.print("3. ROM\n");
		System.out.print("4. None of the above\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==3)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.6  Which of the following is not an input device? \n");
		System.out.print("1. Mouse\n");
		System.out.print("2. Light pen\n");
		System.out.print("3. Keyboard\n");
		System.out.print("4. Printer\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==4)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.7  Name the device which is used to show the display? \n");
		System.out.print("1. Mouse\n");
		System.out.print("2. Monitor\n");
		System.out.print("3. Keyboard\n");
		System.out.print("4. Scanner\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==2)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.8  Name the device a computer store its data in? \n");
		System.out.print("1. Camera\n");
		System.out.print("2. Monitor\n");
		System.out.print("3. Harddrive[HDD]\n");
		System.out.print("4. Scanner\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==3)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.9  Which of the following is not a computer bus? \n");
		System.out.print("1. data bus\n");
		System.out.print("2. timer bus\n");
		System.out.print("3. control bus\n");
		System.out.print("4. address bus\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==2)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.10  What is the full form of lP? \n");
		System.out.print("1. Interface program\n");
		System.out.print("2. Interface protocol\n");
		System.out.print("3. Internet program\n");
		System.out.print("4. Internet protocol\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==4)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.11  Which of the following is not a web browser? \n");
		System.out.print("1. Google Chrome\n");
		System.out.print("2. Firefox\n");
		System.out.print("3. Facebook\n");
		System.out.print("4. Internet Explorer\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==3)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.12  Total number of function keys in a computer keyboard? \n");
		System.out.print("1. 10\n");
		System.out.print("2. 12\n");
		System.out.print("3. 13\n");
		System.out.print("4. 11\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==2)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.13  Which of the following is developed by the Google? \n");
		System.out.print("1. IE\n");
		System.out.print("2. chrome\n");
		System.out.print("3. Firefox\n");
		System.out.print("4. Safari\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==2)
		{
				scr=scr+1;
		}
		j++;
		
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.14  Which web browser is developed by the Google? \n");
		System.out.print("1. IE\n");
		System.out.print("2. chrome\n");
		System.out.print("3. Firefox\n");
		System.out.print("4. Safari\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==2)
		{
				scr=scr+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.15  Who is the father of computer? \n");
		System.out.print("1. Dennis ritchie\n");
		System.out.print("2. Bill Gates\n");
		System.out.print("3. James Gosling \n");
		System.out.print("4. Charles Babbage\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==4)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.16  Which of the following is called brain of the computer? \n");
		System.out.print("1. Monitor\n");
		System.out.print("2. CPU\n");
		System.out.print("3. GUI\n");
		System.out.print("4. Mouse\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==2)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.17  What is long form of CPU \n");
		System.out.print("1. Central Processing Unit\n");
		System.out.print("2. Control Processing Unit\n");
		System.out.print("3. Computer Processing Unit\n");
		System.out.print("4. Computation Programming Unit\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
		if(ans[j]==1)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.18  Which of the following is included in computer System \n");
		System.out.print("1. Hardware\n");
		System.out.print("2. Software\n");
		System.out.print("3. HDD\n");
		System.out.print("4. All of the above\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==4)
		{
				scr=scr+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.19  RAM stands for \n");
		System.out.print("1. Random access memory\n");
		System.out.print("2. Read Only Memory\n");
		System.out.print("3. Remote Access Memory\n");
		System.out.print("4. All of the above\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==1)
		{
				scr=scr+1;
		}
		j++;
		
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.20  ROM stands for \n");
		System.out.print("1. Random access memory\n");
		System.out.print("2. Read Only Memory\n");
		System.out.print("3. Remote Access Memory\n");
		System.out.print("4. All of the above\n");
		System.out.print("Ans:");
		
		try
		{
			ans[j]=sc.nextInt();
			if(ans[j]>=5||ans[j]<=0)
			{
				j--;
				System.out.println("\n\n\n Invalid choice please renter your choice\n\n");
				System.out.print("Ans:");
				ans[j]=sc.nextInt();
				
			}
		}
		
		catch(Exception e){	}
			
		if(ans[j]==2)
		{
				scr=scr+1;
		}
		
		return scr;
		
		
	}
}