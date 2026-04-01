package civil;
import java.util.*;
public class Qc1
{
	public int qc1()
	{
		int []ans= new int [20];
		int scr=0,j=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("\n\n\n==============ALL THE BEST==============\n\n\n ");
		System.out.print("\nQ.1. The carbon content of steel is:?\n");
		System.out.print("1. Less than 0.15%\n");
		System.out.print("2. 2% – 4%\n");
		System.out.print("3. 0.08%\n");
		System.out.print("4. 0.002% – 2.1%\n");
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
		System.out.print("\n\nQ.2.When carbon contents less than 0.1%, steel is called: \n");
		System.out.print("1. Mild steel\n");
		System.out.print("2. Medium carbon steel\n");
		System.out.print("3. Dead steel\n");
		System.out.print("4. Hard steel\n");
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
		System.out.print("\n\nQ.3 Very low carbon steel is used for: \n");
		System.out.print("1. Wires\n");
		System.out.print("2. Wire nails\n");
		System.out.print("3. Screw drivers\n");
		System.out.print("4. Rods\n");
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
		System.out.print("\n\nQ.4 What property does steel impart to an R.C.C. structure?\n");
		System.out.print("1. Compression and tension\n");
		System.out.print("2. Tension\n");
		System.out.print("3. Shear\n");
		System.out.print("4. Compression\n");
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
		System.out.print("\n\nQ.5  Which of the below is not an ISI classified channel section?\n");
		System.out.print("1. ISLC\n");
		System.out.print("2. ISJC\n");
		System.out.print("3. ISHC\n");
		System.out.print("4. ISMC\n");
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
		System.out.print("\n\nQ.6  What is the full form of TMT bars?\n");
		System.out.print("1. Thermo Modified Treated\n");
		System.out.print("2. Thermo Mechanically Treated\n");
		System.out.print("3. Thermal Mechanic Twisted\n");
		System.out.print("4. Thermo Mechanically Twisted\n");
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
		System.out.print("\n\nQ.7  Corrugated sheets are also referred to as: \n");
		System.out.print("1. CS Sheets\n");
		System.out.print("2. CI Sheets\n");
		System.out.print("3. GC Sheets\n");
		System.out.print("4. GI Sheets\n");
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
		System.out.print("\n\nQ.8  Flat iron bars are used generally for: \n");
		System.out.print("1. R.C.C\n");
		System.out.print("2. Grill work\n");
		System.out.print("3. Roofing\n");
		System.out.print("4. Truss\n");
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
		System.out.print("\n\nQ.9  Which of the below is not a disadvantage of using ribbed-torsteel bars?\n");
		System.out.print("1. High labour charge\n");
		System.out.print("2. Not easily identifiable\n");
		System.out.print("3. Weaker than plain round steel\n");
		System.out.print("4. Arc welding is not possible\n");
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
		System.out.print("\n\nQ.10  Steel plates are rarely used for:\n");
		System.out.print("1. Connecting steel beams for extension\n");
		System.out.print("2. Serving as tension members in the truss\n");
		System.out.print("3. Forming built up sections of steel\n");
		System.out.print("4. Providing support in R.C.C structures\n");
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
		System.out.print("\n\nQ.11   For the design of retaining walls the minimum factor of safety against over-turning is taken as \n");
		System.out.print("1. 1.5\n");
		System.out.print("2. 2.0\n");
		System.out.print("3. 2.5\n");
		System.out.print("4. 3.0\n");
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
		System.out.print("\n\nQ.12  The minimum cover in a slab should neither be less than the diameter of bar nor less than \n");
		System.out.print("1. 10mm\n");
		System.out.print("2. 15mm\n");
		System.out.print("3. 20mm\n");
		System.out.print("4. 13mm\n");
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
		System.out.print("\n\nQ.13  Which of the following is not a type of foundation? \n");
		System.out.print("1. Pile foundation\n");
		System.out.print("2. Raft foundation\n");
		System.out.print("3. Column foundation\n");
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
						
			
		if(ans[j]==3)
		{
				scr=scr+1;
		}
		j++;
		
		
		//-----------------------------------------------
		System.out.println("--------------------------------------------------------------------------------------");
		System.out.print("\n\nQ.14  What is the full form of RMC in civil engineering?\n");
		System.out.print("1. Read Mix Concrete.\n");
		System.out.print("2. Reuse Mix Concrete.\n");
		System.out.print("3. Ready Mix Concrete.\n");
		System.out.print("4. Reverse Mix Concrete.\n");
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
		System.out.print("\n\nQ.15  Which of the following is not a type of beam? \n");
		System.out.print("1. Simply supported beam\n");
		System.out.print("2. Cantilever beam\n");
		System.out.print("3. Continuous beam \n");
		System.out.print("4.  None of the above\n");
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
		System.out.print("\n\nQ.16  Which of the following is not a type of cement ?\n");
		System.out.print("1. Portland cement\n");
		System.out.print("2. Sulphate-resistant cement\n");
		System.out.print("3. Fly ash cement\n");
		System.out.print("4. silica cement Answer\n");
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
		System.out.print("\n\nQ.17  Which of the following is not a type of wall?\n");
		System.out.print("1. Load-bearing wall\n");
		System.out.print("2. Partition wall\n");
		System.out.print("3. All of the above\n");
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
		System.out.print("\n\nQ.18  Which of the following is not a type of roof? \n");
		System.out.print("1. Flat roof\n");
		System.out.print("2. Sloping roof\n");
		System.out.print("3. Arched roof\n");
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
		System.out.print("\n\nQ.19  The units of dynamic or absolute viscosity are \n");
		System.out.print("1. Metres\n");
		System.out.print("2. per seckg sec/meter\n");
		System.out.print("3. Newton-sec per meter	\n");
		System.out.print("4. Newtons ex2 per meter\n");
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
		System.out.print("\n\nQ.20  What a civil engineer do in his day today life? \n");
		System.out.print("1. Coding\n");
		System.out.print("2. Cooking\n");
		System.out.print("3. Cleaning\n");
		System.out.print("4. Construction\n");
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