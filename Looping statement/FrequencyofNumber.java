//WAP to find frequency of each digit in given integer

import java.util.*;
public class FrequencyofNumber
{
	public static void main(String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		
		System.out.println("Enter number to find out frequency");
		int f=sc.nextInt();
		
		int count=0;
		int temp=n;
		while(temp!=0)
		{
			int digit=temp%10;
			if(digit==f)
			{
				count++;
			}
			temp=temp/10;
		}
			System.out.println(count);
	}
}
		