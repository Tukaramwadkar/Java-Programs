// Q.2

import java.util.*;
public class OperationApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
	
		do
		{
			System.out.println("-------Menu------");
			System.out.println("1.  Check if a number is prime");
			System.out.println("2. Find the sum of digits of a number");
			System.out.println("3. Reverse number");
			System.out.println("4. Exit");
			
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			
			switch(choice)
			{
				case 1: System.out.println("Enter any number");
						int num=sc.nextInt();
						if(num<=1)
						{
							System.out.println("number is not prime number");
						}
						else 
						{
							boolean flag=true;
							for(int i=2; i<=num/2; i++)
							{
								if(num%i==0){
									flag=false;
									break;
								}
							}
							if(flag)
							{
								System.out.println(num+  " number is prime");
							}
							else{
								System.out.println(num+ " number is not prime");
							}
							
						}
						break;
						
				case 2: System.out.println("Enter two digit or three digit number");
						int number=sc.nextInt();
						int sum=0;
						while(number!=0)
						{
							int digit=number%10;
							sum+=digit;
							number=number/10;
						}
						System.out.println("Sum of digit are:" +sum);
						break;
							
				case 3: System.out.println("Enter number here");
						int n=sc.nextInt();
						int rev=0;
						while(n!=0)
						{
							int digit=n%10;
							rev=rev*10+digit;
							n=n/10;
						}
						System.out.println("Reverse number are" +rev);
						break;
				case 4:System.out.println("Exit Sucessfully!!");
						break;
				default:System.out.println("Invalid choice");
			}
			
		}
		while(true);
	}
}
