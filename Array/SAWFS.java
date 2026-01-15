

import java.util.*; 
public class SAWFS 
{   
	public static void main(String x[]) 
	{  
		Scanner xyz  = new Scanner(System.in); 
		int a[]=new int[9]; 
		int k=3; 
		System.out.println("Enter values in array\n"); 
		for(int i=0; i<a.length;i++) 
		{ 
			a[i]=xyz.nextInt(); 
		} 
		
		int max=Integer.MIN_VALUE; 
		int sum=0; 
		for(int i=0; i<k; i++) 
		{  
			sum=sum+a[i]; 
		} 
		
		for(int i=k; i<a.length; i++) 
		{ 
			sum =sum + a[i]-a[i-k]; 
			if(sum>max) 
			{ 
				max=sum; 
			} 
		}	 
		System.out.printf("Max value is %d\n",max); 
     
	}  
}