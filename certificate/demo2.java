 import java.util.*;
 class demo1 extends Thread
 {
    public void run()
	{  
	   for(int i=0;i<5;i++)
     {
        System.out.println(i);
     }
  }
}  
class demo2 extends demo1
{
	 public static void main(String []args)
	 {
		  demo1 d1 =new demo1();
		  d1.start();
		  
	 }
}