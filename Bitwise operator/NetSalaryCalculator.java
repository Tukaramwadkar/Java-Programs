import java.util.*;
public class NetSalaryCalculator
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Basic Salary");
		double basic=sc.nextDouble();
		
		System.out.println("Enter HRA percentage");
		double hraPercent=sc.nextDouble();
		
		System.out.println("Enter DA percentage");
		double daPercent=sc.nextDouble();
		
		System.out.println("Enter Tax Percentage");
		double taxPercent=sc.nextDouble();
		
		
		double hra=(hraPercent/100)* basic;
		double da=(daPercent/100)* basic;
		double grossSalary=basic + hra + da;
		double tax=(taxPercent/100)* grossSalary;
		double netSalary=grossSalary-tax;
		
		
		System.out.println("\n---Salary Details---");
		System.out.println("Gross Salary="  +grossSalary);
		System.out.println("Tax Amount=" +tax);
		System.out.println("Net Salary="  +netSalary);
	}
}
		
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Bitwise operator>javac NetSalaryCalculator.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Bitwise operator>java NetSalaryCalculator
Enter Basic Salary
20000
Enter HRA percentage
2
Enter DA percentage
2
Enter Tax Percentage
2

---Salary Details---
Gross Salary=20800.0
Tax Amount=416.0
Net Salary=20384.0
