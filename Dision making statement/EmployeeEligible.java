//Q34. Check whether a given employee is eligible for bonus: 
  
//Input: Years of service and salary. 
//Logic: If service > 5 years, give 5% bonus. 
//Output: Display bonus amount or no bonus. 


import java.util.*;
public class EmployeeEligible
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter your salary");
		double salary=sc.nextDouble();
		
		System.out.println("Enter your year of service");
		int years=sc.nextInt();
	
		
		if (years > 5)
		{
		double bonus=salary*0.05;
		System.out.println("Bonus amount: Rs" +bonus);
		}
		else
		{
		System.out.println("Not eligible for bonus");
		}
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EmployeeEligible
Enter your salary
56000
Enter your year of service
3
Not eligible for bonus