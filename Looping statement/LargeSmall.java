//to check largest and smallest digit from given number

import java.util.*;
public class LargeSmall
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in );
		int num=sc.nextInt();
		
		int digit;
		int max=0;
		int min=9;
		
		int temp=num;
		
		while(temp>0)
		{
			digit=temp%10;
			if (digit>max)
			{
				max=digit;
			}
			if(digit<min)
			{
				min=digit;
			}
			temp=temp/10;
		}
		
		System.out.println("Largest digit: " +max);
		System.out.println("Smallest digit: " +min);
	}
}