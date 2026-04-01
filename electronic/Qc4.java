package electronic;
import java.util.*;

public class Qc4
{	
	public int qc4() 
	{
		int s=0,j=0;
		int ans[]=new int[20];
		Scanner sc=new Scanner(System.in);
		System.out.print("\n\n\n==============ALL THE BEST===============\n\n\n");
		System.out.print("\nQ.1. Which of the following is a type of semiconductor material?\n");
		System.out.print("1. Glass \n"); 
		System.out.print("2. Copper \n"); 
		System.out.print("3. Silicon \n"); 
		System.out.print("4. Lead \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.2. Which of the following is a passive electronic component?\n");
		System.out.print("1. Resistor \n"); 
		System.out.print("2. Transistor \n"); 
		System.out.print("3. Diode \n"); 
		System.out.print("4. Integrated circuit \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;

//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.3. Which type of amplifier has the highest gain?\n");
		System.out.print("1. Class A \n"); 
		System.out.print("2. Class B \n"); 
		System.out.print("3. Class AB \n"); 
		System.out.print("4. Class C \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
	//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.4. Which type of wave is used to transmit television signals?\n");
		System.out.print("1. AM wave \n"); 
		System.out.print("2. FM wave \n"); 
		System.out.print("3. Sine wave \n"); 
		System.out.print("4. Carrier wave \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.5. Which of the following is an example of digital modulation?\n");
		System.out.print("1. Amplitude modulation \n"); 
		System.out.print("2. Frequency modulation \n"); 
		System.out.print("3. Phase modulation \n"); 
		System.out.print("4. Pulse code modulation \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.6. Which of the following is not a type of filter? \n");
		System.out.print("1. High-pass filter \n"); 
		System.out.print("2. Low-pass filter \n"); 
		System.out.print("3. Band-pass filter \n"); 
		System.out.print("4. Phase filter \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.7. Which type of logic gate performs the Boolean OR operation?\n");
		System.out.print("1. AND gate \n"); 
		System.out.print("2. OR gate \n"); 
		System.out.print("3. XOR gate \n"); 
		System.out.print("4. NAND gate \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;		
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.8. Which of the following is a type of memory?\n");
		System.out.print("1. Flash memory \n"); 
		System.out.print("2. Solid-state memory \n"); 
		System.out.print("3. Magnetic memory \n"); 
		System.out.print("4. All of the above \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
		
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.9. Which of the following is a type of digital signal?\n");
		System.out.print("1. Sine wave \n"); 
		System.out.print("2. Square wave \n"); 
		System.out.print("3. Triangle wave \n"); 
		System.out.print("4. Sawtooth wave \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
	
	//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.10. Which of the following is an example of an analog-to-digital converter (ADC)? \n");
		System.out.print("1. Voltage divider \n"); 
		System.out.print("2. Schmitt trigger \n"); 
		System.out.print("3. Flash converter \n"); 
		System.out.print("4. Flip-flop \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
	
	//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.11. Which of the following is a type of radio communication?\n");
		System.out.print("1. Bluetooth \n"); 
		System.out.print("2. Ethernet \n"); 
		System.out.print("3. USB \n"); 
		System.out.print("4. HDMI\n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
	
	//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.12. Which of the following is not a type of transmission medium?\n");
		System.out.print("1. Fiber optic cable \n"); 
		System.out.print("2. Twisted pair cable \n"); 
		System.out.print("3. Coaxial cable \n"); 
		System.out.print("4. Transistor \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
	
	//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.13. Which of the following is a type of antenna? \n");
		System.out.print("1. Dipole antenna \n"); 
		System.out.print("2. Capacitor \n"); 
		System.out.print("3. Transistor \n"); 
		System.out.print("4. Resistor \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
	
	//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.14. Which of the following is not a type of modulation? \n");
		System.out.print("1. Amplitude modulation \n"); 
		System.out.print("2. Frequency modulation \n"); 
		System.out.print("3. Phase modulation \n"); 
		System.out.print("4. Digital modulation \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;
	
	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.15. Which of the following is a type of multiplexing?\n");
		System.out.print("1. Time division multiplexing \n"); 
		System.out.print("2. Frequency division multiplexing \n"); 
		System.out.print("3. Code division multiplexing \n"); 
		System.out.print("4. All of the above \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
	
	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.16. Which of the following is a type of digital logic family? \n");
		System.out.print("1. TTL \n"); 
		System.out.print("2. ECL \n"); 
		System.out.print("3. CMOS \n"); 
		System.out.print("4. All of the above \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
	
	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.17. Which of the following is a type of diode? \n");
		System.out.print("1. Zener diode \n"); 
		System.out.print("2. Light-emitting diode \n"); 
		System.out.print("3. Schottky diode \n"); 
		System.out.print("4. All of the above \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
	
	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.18. What is the purpose of a transistor?\n");
		System.out.print("1. To amplify signals \n"); 
		System.out.print("2. To store data \n"); 
		System.out.print("3. To generate radio waves \n"); 
		System.out.print("4. To convert AC to DC \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
	
	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.19. Which type of semiconductor material is commonly used in electronic devices?\n");
		System.out.print("1. Glass \n"); 
		System.out.print("2. Copper \n"); 
		System.out.print("3. Silicon \n"); 
		System.out.print("4. Lead \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
		j++;	
	
//---------------------------------------------------------------------------------
		System.out.println("-------------------------------------------------------------------");
		System.out.print("\nQ.20. What is the unit of measurement for frequency? \n");
		System.out.print("1. Hertz \n"); 
		System.out.print("2. Watts \n"); 
		System.out.print("3. Amps \n"); 
		System.out.print("4. Volts \n"); 
		System.out.print("Ans: ");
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
			s=s+1;
		}
			
	return (s);
	}
}