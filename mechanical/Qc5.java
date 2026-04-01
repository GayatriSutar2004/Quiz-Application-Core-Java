package mechanical;
import java.util.*;
public class Qc5
{
	public void qc5()
	{
		int []ans= new int [20];
		int score=0,j=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("\n\n\n==============ALL THE BEST==============\n\n\n ");
		System.out.print("\nQ.1. What is the unit of power in the SI system?\n");
		System.out.print("1. Joule\n");
		System.out.print("2. Watt\n");
		System.out.print("3. Newton\n");
		System.out.print("4. Kilogram\n");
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
				
		if(ans[j]==2)
		{
				score=score+1;
		}
		j++;
		//----------------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
        System.out.print("\n\nQ.2.Which law states that the internal energy of an ideal gas is directly proportional to its temperature?\n");
		System.out.print("1. Boyle's Law\n");
		System.out.print("2. Charles' Law\n");
		System.out.print("3. Joule's Law\n");
		System.out.print("4. Avogadro's Law\n");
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
				score=score+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.3 What is the function of a governor in a steam engine?\n");
		System.out.print("1. To maintain constant pressure in the engine\n");
		System.out.print("2. To control the flow of steam in the engine\n");
		System.out.print("3. To regulate the speed of the engine\n");
		System.out.print("4. To control the temperature of the engine\n");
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
				score=score+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.4 What is the function of a flywheel in a reciprocating engine?\n");
		System.out.print("1. To store energy\n");
		System.out.print("2. To smooth out the power output\n");
		System.out.print("3. To increase the engine's power\n");
		System.out.print("4. To reduce the engine's fuel\n");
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
				score=score+1;
		}
		j++;
	//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.5  Which type of valve is commonly used in an internal combustion engine?\n");
		System.out.print("1. Butterfly valve\n");
		System.out.print("2. Ball valve\n");
		System.out.print("3. Check valve\n");
		System.out.print("4. Poppet valve\n");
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
			score=score+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.6  What is the function of a torque converter in an automatic tansmission?\n");
		System.out.print("1. To control the flow of oil in the transmission\n");
		System.out.print("2. To convert engine torque into hydraulic pressure\n");
		System.out.print("3. To provide a mechanical linkage between the engine and the transmission\n");
		System.out.print("4. To multiply the engine's torque output\n");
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
			score=score+1;

		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.7  Which type of brake uses hydraulic pressure to apply force to the brake pads? \n");
		System.out.print("1. Drum brake\n");
		System.out.print("2. Disc brake\n");
		System.out.print("3. Hand brake\n");
		System.out.print("4. Parking brake\n");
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
				score=score+1;
		}
		j++;
		
//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.8  What is the function of a turbocharger in an engine?\n");
		System.out.print("1. To reduce engine noise\n");
		System.out.print("2. To improve fuel efficiency\n");
		System.out.print("3. To increase engine power D. To reduce engine emissions\n");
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
				score=score+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.9  Which type of engine has a rotating assembly that is powered by expanding gases?\n");
		System.out.print("1. Reciprocating engine\n");
		System.out.print("2. Turbine engine\n");
		System.out.print("3. Stirling engine\n");
		System.out.print("4. Diesel engine\n");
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
				score=score+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.10  What is the function of a camshaft in an engine? \n");
		System.out.print("1. To provide air to the engine B. To provide fuel to the engine\n");
		System.out.print("2. To open and close the engine's valves\n");
		System.out.print("3. To ignite the fuel in the engine\n");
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
				score=score+1;
		}
		j++;
		
		//-----------------------------------------------
	    System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.11  Which type of transmission uses a set of gears to change the ratio between the engine and the wheels? \n");
		System.out.print("1. Manual transmission\n");
		System.out.print("2. Automatic transmission\n");
		System.out.print("3. Continuously variable transmission\n");
		System.out.print("4.  Dual-clutch transmission \n");
		System.out.print("Ans:");
		ans[j]=sc.nextInt();
			
		if(ans[j]==1)
		{
				score=score+1;
		}
		j++;
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.12  What is the function of a catalytic converter in an engine? \n");
		System.out.print("1. To reduce engine noise\n");
		System.out.print("2. To improve fuel efficiency\n");
		System.out.print("3. To increase engine power \n");
		System.out.print("4. To reduce engine emissions\n");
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
				score=score+1;
		}
		j++;

		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.13  In an Anderson bridge, the unknown inductance is measured in terms of\n");
		System.out.print("1. Known inductance and resistance\n");
		System.out.print("2. Known capacitance and resistance\n");
		System.out.print("3. Known resistance\n");
		System.out.print("4.  Known inductance\n");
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
				score=score+1;
		}
		j++;
//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.14  The resistance in the circuit of the moving coil of a dynamometer wattmeter should be \n");
		System.out.print("1. Almost zero\n");
		System.out.print("2. Low\n");
		System.out.print("3. High\n");
		System.out.print("4. None of the above\n");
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
				score=score+1;
		}
		j++;
		//-----------------------------------------------
	    System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.15  Which of the following devices may be used for extending the range of instruments?\n");
		System.out.print("1. Shunts\n");
		System.out.print("2. Multipliers\n");
		System.out.print("3. Current transformers\n");
        System.out.print("4. All of the above\n");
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
				score=score+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.16  Which of the following essential features is possessed by an indicating instrument?\n");
		System.out.print("1. Deflecting device\n");
		System.out.print("2. Controlling device\n");
		System.out.print("3. Damping device\n");
		System.out.print("4. All of the above\n");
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
				score=score+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.17  In a Meggar controlling torque is provided by\n");
		System.out.print("1. Spring\n");
		System.out.print("2. Gravity\n");
        System.out.print("3. Coil\n");
		System.out.print("4. Eddy current\n");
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
				score=score+1;
		}
		j++;
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.18  The ratio of maximum displacement deviation to full scale deviation of the instrument is called \n");
		System.out.print("1. Static sensitivity\n");
		System.out.print("2. Dynamic deviation\n");
		System.out.print("3. Linearity\n");
		System.out.print("4. Precision or accuracy\n");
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
				score=score+1;
		}
		j++;
//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.19  Various adjustments in an energy meter include\n");
		System.out.print("1. Light load or friction\n");
		System.out.print("2. Lag and creep\n");
		System.out.print("3. Overload and voltage compensation\n");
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
				score=score+1;
		}
		j++;
		
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
        System.out.print("\n\nQ.20  E.m.f. of a Weston cell is accurately measured by \n");
		System.out.print("1. Electrostatic voltmeter\n");
		System.out.print("2. Hot wire voltmeter\n");
		System.out.print("3. Isothermal voltmeter\n");
		System.out.print("4. Electrodynamic voltmeter\n");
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
				score=score+1;
		}
		
	}
}