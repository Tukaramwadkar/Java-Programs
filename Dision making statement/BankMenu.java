//Q58. Develop a program to simulate a basic banking menu: 
//1: Deposit 
//2: Withdraw 
//3: Check Balance 
// 4: Exit 
 //Use a switch to handle user choice and print appropriate messages. 


import java.util.*;
public class BankMenu
{
	public static void main(String[]x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Please choose the choice between(1-4)");
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("Deposit");
			break;
		case 2:
			System.out.println("Withdraw");
			break;
		case 3:
			System.out.println("Check Balance");
			break;
		case 4:
			System.out.println("Exit");
			break;
		default:
			System.out.println("Invalid choice");
		}
	}
}
			
//output

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac BankMenu.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java BankMenu
Please choose the choice between(1-4)
2
Withdraw

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java BankMenu
Please choose the choice between(1-4)
4
Exit
		