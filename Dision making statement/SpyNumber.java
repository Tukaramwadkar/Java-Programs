//Q23. Write a java program to Check Number Is Spy Number or Not. 

import java.util.*;
public class SpyNumber
{
	public static void main (String [] x)
	{
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();// 1412
	
	int sum=0,p=1,rem;
	
	
	 rem=num%10;//141  2	
	 sum=sum+rem;  //2
	 p=p*rem;//2
	
	 num=num/10;  //141
	//-----------------------------------
	 rem=num%10;//14  1   	
	 sum=sum+rem;  //2+1=3
	 p=p*rem;//2  2
	
	 num=num/10;  //14
	
	//--------------------------------
	
	rem=num%10;//1 4     	
	 sum=sum+rem;  //2+1=3+4=7
	 p=p*rem;//2  2*4=8
	
	 num=num/10;  //1  
	
	
	//---------------------------
	
	rem=num%10;//1      	
	 sum=sum+rem;  //2+1=3+4=7+1=8
	 p=p*rem;//2  2*4=8*1=8
	
	 num=num/10;  //0  
	
		
	
		if (sum==p)
		{
		System.out.println("Number is spy");
		}
		else
		{
		System.out.println("Number is not spy");
		}
	}
}
