
//Q.4

import java.util.*;
public class CountOperation
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		int count=0;
		int digit=0;
		int n2;
		do{
			System.out.println("====count operation======");
			System.out.println("1. count number of digit");
			System.out.println("2. count how many digit are even");
			System.out.println("3. find product of all odd digits");
			System.out.println("4. check number is armstrong number");
			System.out.println("5. Exit t");
			
			
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			
			switch(choice)
			{
				case 1: 
						while(num!=0)
						{
							count++;
							
							num=num/10;
							
						
						}
						System.out.println("Digit in number are " +count);
				break;
				case 2: int even=0;
						n2=num;
						
						while(n2!=0)
						{
							digit=n2%10;
							if(digit%2==0)
							{
								even++;
								n2=n2/10;
							}
							
						}
						System.out.println("even digit are" +count);
						
				break;
				
			}
		}

		while(true);
	}
}
			
		
			

