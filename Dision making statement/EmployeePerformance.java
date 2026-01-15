//Q41. Employee salary hike based on performance and years of service: 
//●	Input: Basic salary, Years of service, Performance rating (1–5)
// ● Logic: 
//○	If rating >= 4 and service > 5 yrs → 20% hike 
//○ Else if rating >= 3 → 10% 
//○ Else → 5% 
//●	Output: New salary. 
  
import java.util.*;
public class EmployeePerformance
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter basic salary of employee:");
		double basicSalary=sc.nextDouble();
		
		System.out.println("Enter year of services:");
		int service=sc.nextInt();
		
		System.out.println("Enter performance rating of employee:");
		int rating=sc.nextInt();
		double hikepercentage;
		
		if(rating>=4 && service>5)
		{
	     hikepercentage=0.20;
		}
		else if(rating>=3)
		{
		hikepercentage=0.10;
		}
		else
		{
		hikepercentage=0.05;
		}
	  
		double newSalary=basicSalary * (1 + hikepercentage);
		
		System.out.println("new salary after hike: Rs "  +newSalary);
	}
}