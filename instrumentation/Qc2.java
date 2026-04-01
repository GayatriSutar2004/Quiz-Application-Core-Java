package instrumentation;
import java.util.*;
public class Qc2
{
	public int qc2()
	{
		int []ans= new int [20];
		int scr=0,j=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("\n\n\n==============ALL THE BEST==============\n\n\n ");
		System.out.print("\nQ.1. What is the purpose of an instrumentation amplifier?\n");
		System.out.print("1. To amplify signals from sensors\n");
		System.out.print("2. To amplify signals from power supplies\n");
		System.out.print("3. To amplify signals from speakers\n");
		System.out.print("4. To amplify signals from antennas\n");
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
		System.out.print("\n\nQ.2.Which type of sensor would be best for measuring temperature? \n");
		System.out.print("1. Thermocouple\n");
		System.out.print("2. Strain gauge\n");
		System.out.print("3. Accelerometer\n");
		System.out.print("4. Load cell\n");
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
		System.out.print("\n\nQ.3 Which of the following is not a type of pressure sensor? \n");
		System.out.print("1. Piezoresistive\n");
		System.out.print("2. Capacitive\n");
		System.out.print("3. Inductive\n");
		System.out.print("4. Optical\n");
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
		System.out.print("\n\nQ.4 What is the purpose of a transducer?\n");
		System.out.print("1. To measure temperature\n");
		System.out.print("2. To convert one form of energy to another\n");
		System.out.print("3. To measure pressure\n");
		System.out.print("4. To amplify signals\n");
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
		System.out.print("\n\nQ.5  Which type of sensor is used to measure acceleration? \n");
		System.out.print("1. Thermocouple\n");
		System.out.print("2. Strain gauge\n");
		System.out.print("3. Accelerometer\n");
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
		System.out.print("\n\nQ.6  Which type of control system uses feedback to adjust the output?\n");
		System.out.print("1. Open-loop\n");
		System.out.print("2. Closed-loop\n");
		System.out.print("3. Proportional-integral-derivative (PID)\n");
		System.out.print("4.  Sequential\n");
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
		System.out.print("\n\nQ.7  What is the purpose of a signal conditioner? \n");
		System.out.print("1. To amplify signals\n");
		System.out.print("2. To filter signals\n");
		System.out.print("3. To convert signals\n");
		System.out.print("4. All of the above\n");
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
		System.out.print("\n\nQ.8  Which of the following is not a type of flow meter? \n");
		System.out.print("1. Venturi meter\n");
		System.out.print("2. Ultrasonic meter\n");
		System.out.print("3. Capacitive meter\n");
		System.out.print("4. Magnetic meter\n");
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
		System.out.print("\n\nQ.9  Which of the following is not a type of level sensor? \n");
		System.out.print("1. Float\n");
		System.out.print("2. Ultrasonic\n");
		System.out.print("3. Radar\n");
		System.out.print("4. Capacitive\n");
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
		System.out.print("\n\nQ.10  Which type of sensor is used to measure strain? \n");
		System.out.print("1.  Thermocouple\n");
		System.out.print("2. Strain gauge\n");
		System.out.print("3. Accelerometer\n");
		System.out.print("4. Load cell\n");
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
		System.out.print("\n\nQ.11  What is the purpose of a data acquisition system? \n");
		System.out.print("1. To collect data from sensors\n");
		System.out.print("2. To analyze data\n");
		System.out.print("3. To store data\n");
		System.out.print("4. All of the above\n");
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
		System.out.print("\n\nQ.12  Which type of sensor is used to measure humidity? \n");
		System.out.print("1. Thermocouple\n");
		System.out.print("2. Strain gauge\n");
		System.out.print("3. Accelerometer\n");
		System.out.print("4. Humidity sensor\n");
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
		System.out.print("\n\nQ.13  Which type of sensor is used to measure pH \n");
		System.out.print("1. Thermocouple\n");
		System.out.print("2. Strain gauge\n");
		System.out.print("3. Accelerometer\n");
		System.out.print("4. pH sensor\n");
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
		System.out.print("\n\nQ.14  What is the purpose of a multiplexer? \n");
		System.out.print("1. To amplify signals\n");
		System.out.print("2. To filter signals\n");
		System.out.print("3. To convert signals\n");
		System.out.print("4. To select one signal from many\n");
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
		System.out.print("\n\nQ.15  Which type of control system uses a mathematical model to predict the output? \n");
		System.out.print("1. Open-loop\n");
		System.out.print("2. Closed-loop\n");
		System.out.print("3. Proportional-integral-derivative (PID) \n");
		System.out.print("4. Model-based\n");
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
		System.out.print("\n\nQ.16  Which type of sensor is used to measure gas concentration? \n");
		System.out.print("1. Thermocouple\n");
		System.out.print("2. Strain gauge\n");
		System.out.print("3. Accelerometer\n");
		System.out.print("4. Gas sensor\n");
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
		System.out.print("\n\nQ.17  Transmission line are used for\n");
		System.out.print("1. Output signal\n");
		System.out.print("2. Input signal\n");
		System.out.print("3. Signal transfer\n");
		System.out.print("4. All of the mentioned\n");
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
		System.out.print("\n\nQ.18  An instrumentation system does not include \n");
		System.out.print("1. Transducer\n");
		System.out.print("2. Instrumentation amplifier\n");
		System.out.print("3. Automatic process controller\n");
		System.out.print("4. Tester\n");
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
		System.out.print("\n\nQ.19  The length of the transmission lines are \n");
		System.out.print("1. Longer than 10 meters\n");
		System.out.print("2. Shorter than 10 meters\n");
		System.out.print("3. Equals to 10 meters\n");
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
			
		if(ans[j]==4)
		{
				scr=scr+1;
		}
		j++;
		
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.20  What are the features of instrumentation amplifier\n");
		System.out.print("1. Low noise\n");
		System.out.print("2. High gain accuracy\n");
		System.out.print("3. Low thermal and time drift\n");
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
		
		return scr;
		
		
	}
}