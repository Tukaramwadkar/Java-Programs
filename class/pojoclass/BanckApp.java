/*
10. Bank Account Balance Update
Task:
 Create a BankAccount class with fields: accountHolderName and balance.
 In the main method:
Create a BankAccount object.
Deposit an amount into the account and print the updated balance.
Explanation:
 This introduces updating object fields and performing logical operations.
 */
 
 import java.util.*;
class BankAccount
{
	private String name;
	private int balance;
	
	public void setAccountHolder(String name)
	{
		this.name=name;
	}
	public String getAccountHolder()
	{
		return name;
	}
	
	public void setBalance(int balance )
	{
		this.balance=balance;
	}
	public int getBalance()
	{
		return balance;
	}
	
	public void deposit(double deposit)
	{
		 balance+=deposit;
		 return balance;
	}
	
}
public class BanckApp
{
	public static void main(String [] x)
	{
		BankAccount b1=new BankAccount();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter BankHolderName   Balance ");
		String name=sc.nextLine();
		int balance=sc.nextInt();
		
		b1.setAccountHolder(name);
		b1.setBalance(balance);
		

		System.out.println("Enter deposit amount");
		double deposit=sc.nextDouble();
		double oldBalance=b1.getBalance();
		
		double totalBalance=b1.deposit(deposit);
		
		
		System.out.println("===========================================================");
		System.out.println("AHolder_Name    C_Balance     Deposit_Amount     T_Balance");
	
		System.out.println(b1.getAccountHolder()+"      "+oldBalance+"     "+deposit+"       "+totalBalance);
	}
}
	