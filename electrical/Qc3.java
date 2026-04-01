package electrical;
import java.util.*;
public class Qc3

{
	public int qc3()
	{
		int []ans= new int [20];
		int scr=0,j=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("\n\n\n==============ALL THE BEST==============\n\n\n ");
		System.out.print("\nQ.1. Which of the following is an insulator material?\n");
		System.out.print("1. Copper\n");
		System.out.print("2. Aluminum\n");
		System.out.print("3. Glass\n");
		System.out.print("4. Silver\n");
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
		System.out.print("\n\nQ.2. Which of the following devices is used to regulate voltage? \n");
		System.out.print("1. Transformer\n");
		System.out.print("2. Capacitor\n");
		System.out.print("3. Diode\n");
		System.out.print("4. Voltage Regulator\n");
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
		System.out.print("\n\nQ.3 The unit of capacitance is\n");
		System.out.print("1. Henry\n");
		System.out.print("2. Ohm\n");
		System.out.print("3. Farad\n");
		System.out.print("4. Watt\n");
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
						
		ans[j]=sc.nextInt();
			
		if(ans[j]==3
		)
		{
				scr=scr+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.4 The unit of electric current is:n");
		System.out.print("1. Volt\n");
		System.out.print("2. Ampere\n");
		System.out.print("3. Watt\n");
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
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.5  Which law describes the relationship between electric current, voltage, and resistance?\n");
		System.out.print("1. Faraday's Law\n");
		System.out.print("2. Ohm's Law\n");
		System.out.print("3. Coulomb's Law\n");
		System.out.print("4. Ampere's Law\n");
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
		System.out.print("\n\nQ.6  Which device is used to store electric charge? \n");
		System.out.print("1. Resistor\n");
		System.out.print("2. Capacitor\n");
		System.out.print("3. Transistor\n");
		System.out.print("4. Inductor\n");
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
		System.out.print("\n\nQ.7  Which of the following is a passive component? \n");
		System.out.print("1. Transistor\n");
		System.out.print("2. Dioden\n");
		System.out.print("3. Capacitor\n");
		System.out.print("4. Integrated Circuit\n");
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
		System.out.print("\n\nQ.8  Which of the following is a semiconductor device?\n");
		System.out.print("1. Transistor\n");
		System.out.print("2. Dioden\n");
		System.out.print("3. Capacitor\n");
		System.out.print("4. Integrated Circuit\n");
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
		System.out.print("\n\nQ.9  Which of the following is a digital logic gate?\n");
		System.out.print("1. Resistor\n");
		System.out.print("2. Capacitor\n");
		System.out.print("3. NAND Gate\n");
		System.out.print("4. Inductor\n");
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
		System.out.print("\n\nQ.10  Which of the following devices is used to amplify electrical signals?\n");
		System.out.print("1. Resistor\n");
		System.out.print("2. Capacitor\n");
		System.out.print("3. NAND Gate\n");
		System.out.print("4. Transistor\n");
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
		System.out.print("\n\nQ.11  Which of the following is a type of oscillator? \n");
		System.out.print("1. Wien Bridge Oscillator\n");
		System.out.print("2. Voltage Regulator\n");
		System.out.print("3. NAND Gate\n");
		System.out.print("4. Inductor\n");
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
		System.out.print("\n\nQ.12  Which of the following is used to convert AC voltage to DC voltage? \n");
		System.out.print("1. Resistor\n");
		System.out.print("2. Capacitor\n");
		System.out.print("3. NAND Gate\n");
		System.out.print("4. Rectifier\n");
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
		System.out.print("\n\nQ.13  Which of the following is used to measure electrical resistance?\n");
		System.out.print("1. Multimeter\n");
		System.out.print("2. Oscilloscope\n");
		System.out.print("3. Function Generator\n");
		System.out.print("4. Logic Analyzer\n");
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
		System.out.print("\n\nQ.14  Which of the following is a type of motor? \n");
		System.out.print("1. Diode\n");
		System.out.print("2. Capacitor\n");
		System.out.print("3. Induction Motor\n");
		System.out.print("4. Transformer\n");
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
		System.out.print("\n\nQ.15  Which of the following is a type of transformer? \n");
		System.out.print("1. Voltage Regulator Transformer\n");
		System.out.print("2. Current Transformer\n");
		System.out.print("3. Signal Transformer \n");
		System.out.print("4. Isolation Transformer\n");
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
		System.out.print("\n\nQ.16  Which of the following is a type of electrical circuit?\n");
		System.out.print("1. Parallel Circuit\n");
		System.out.print("2. Series Circuit\n");
		System.out.print("3. Both a and b\n");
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
		System.out.print("\n\nQ.17  Which of the following is a type of electrical cable?\n");
		System.out.print("1. Coaxial Cable\n");
		System.out.print("2. Fiber Optic Cable\n");
		System.out.print("3. Twisted Pair Cable\n");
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
		System.out.print("\n\nQ.18  Which of the following is a type of electrical switch? \n");
		System.out.print("1. Single Pole Single Throw (SPST) Switch\n");
		System.out.print("2. Double Pole Double Throw (DPDT) Switch\n");
		System.out.print("3. Both a and b\n");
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
		System.out.print("\n\nQ.19  How many directions can the electric field at a point \n");
		System.out.print("1. 0\n");
		System.out.print("2. 1\n");
		System.out.print("3. 2\n");
		System.out.print("4. 5\n");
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
		System.out.print("\n\nQ.20  Which of the following type of circuits in electrical engineering cannot be analyzed using Ohm's law? \n");
		System.out.print("1. Unilateral\n");
		System.out.print("2. Bilateral\n");
		System.out.print("3. Linear\n");
		System.out.print("4. Conductors\n");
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