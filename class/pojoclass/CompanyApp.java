/*
5. Company Profit Margin
Task:
 Create a Company class with fields: companyName, revenue, and expenses.
 In the main method:
Create a Company object.
Calculate the profit margin (profit/revenue) and display the result.
Explanation:
 This introduces basic mathematical operations and accessing object fields.
*/

import java.util.*;
class Company
{
	private String companyname;
	private double revenue;
	private double expenses;
	
	public void setCName(String companyname)
	{
		this.companyname=companyname;
	}
	public String getCName()
	{
		return companyname;
	}
	
	public void setRevenue(double revenue)
	{
		this.revenue=revenue;
	}
	public double getRevenue()
	{
		return revenue;
	}
	
	public void setExpenses(double expenses)
	{
		this.expenses=expenses;
	}
	public double getExpenses()
	{
		return expenses;
	}

}

public class CompanyApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		Company c1=new Company();
		System.out.println("Enter company: Name  Revenue    Expenses");
		String companyname=sc.nextLine();
		double revenue=sc.nextDouble();
		double expenses=sc.nextDouble();
		
		c1.setCName(companyname);
		c1.setRevenue(revenue);
		c1.setExpenses(expenses);
		
		double profit=c1.getRevenue()-c1.getExpenses();
		double profitMargin=(profit/c1.getRevenue())*100;
		
		System.out.println("======================================================");
		System.out.println("Company:" +c1.getCName());
		System.out.println("Revenue:" +c1.getRevenue());
		System.out.println("Expenses:" +c1.getExpenses());
		System.out.println("-------------------------------------------------------");
		System.out.println("profit:" +profit);
		System.out.println("Profit Margin:" +profitMargin+ "%");
	}
}