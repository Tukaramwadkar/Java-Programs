//check number is Duck number or not

import java.util.*;
public class DuckNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int rem=0;
		while(num!=0)
		{
			rem=num%10;
			num=num/10;
			if(rem==0)
			{
				//System.out.println("Number is Duck number");
				break;
			}
			
		}
		if(rem == 0){
			System.out.println("Number is Duck number");
		}else{
			System.out.println("Number is not Duck number");
		}
	}
	
}
			