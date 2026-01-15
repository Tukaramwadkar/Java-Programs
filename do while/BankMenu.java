/*  Q.1 Problem Statement: 
Write a menu-driven program using do-while and switch-case to perform operations on  
a bank account balance (initial balance entered by user): 
1. Deposit money. 
2. Withdraw money (only if sufficient balance). 
3. Check current balance. 
4. Exit. 
Program should repeatedly allow operations until exit. 
*/

import java.util.*;
public class BankMenu
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your bank balance");
		     int balance=sc.nextInt();
		
	
		
		do
		{
			
			
			System.out.println("-------Bank Menu------");
			System.out.println("1.  Deposit money");
			System.out.println("2. Withdraw money");
			System.out.println("3. check current balance");
			System.out.println("4. Exit");
			
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			int totalwithdraw;
			if(choice==4)
			{
				System.out.println("Good by");
				break;
			}
			
			switch(choice)
			{
				case 1: System.out.println("Enter deposit money");
						int deposit=sc.nextInt();
						balance+=deposit;
						System.out.println("Sucessfully deposit! New balance:" +balance );
						break;
						
				case 2: System.out.println("Enter amount for withdraw");
						int withdraw=sc.nextInt();

						if(withdraw>0 && withdraw<=balance)
						{
							balance-=withdraw;
							System.out.println("Sucessfully withdraw! your current balance is! " +balance);
						}
						else if(withdraw>balance)
						{
							System.out.println("Insufficient balance");
						}
						else
						{
							System.out.println("Invalid withdraw amount!");
						}
						break;
				case 3: System.out.println("current balance:" +balance);
						break;
						
				case 4: System.out.println("Exiting thank you!" );
						break;
						
				default:System.out.println("Invalid  choice!!! Please try again");
			}	
		}while(true);
	}
}
			
			
		