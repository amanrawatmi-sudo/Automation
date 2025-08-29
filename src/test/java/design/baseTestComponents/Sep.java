package design.baseTestComponents;

import java.util.ArrayList;
import java.util.Arrays;

public class Sep {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         
		     int num=1534;
		     
		     if(arm(num)==true)
		     {
		    	 System.out.println("It is an armstrong number"+num);
		     }
		     else
		    	 System.out.println("It is not an armstrong number"+num);
	}
	
	public static boolean arm(int num)
	{
		int originalnum=num;
		int sum=0;
	     int size = String.valueOf(num).length();
	     while(num>0)
	     {
	    	 int digit =num%10;
	    	 sum += Math.pow(digit, size);
	    	 num/=10;
	     }
	     if(originalnum==sum)
		   return true;
	     else
	    	 return false;
		
	}
	
}


