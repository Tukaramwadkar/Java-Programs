//Q14. Write a java program to input the basic salary of an employee and calculate 
//its Gross salary according to the following. 
//                                Basic Salary <= 10000 : HRA = 20%, DA = 80% 
//                                 Basic Salary <= 20000 : HRA = 25%, DA = 90% 
//									Basic Salary > 20000 : HRA = 30%, DA = 95% 
//



import java.util.*;
public class GrossSalaryCalculation
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter basic salary");
		double basic=sc.nextDouble();
		
		double hra, da, gross;
		
		if(basic<=10000)
		{
		  hra=0.20*basic;
		  da=0.80*basic;
		}
		else if(basic <=20000)
		{
		  hra=0.25*basic;
		  da=0.90*basic;
		}
		else
		{
		hra=0.30*basic;
		da=0.95*basic;
		}
		
		gross=basic+hra+da;
		System.out.println("Gross salary=" +gross);
	}
}

//output

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac GrossSalaryCalculation.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java GrossSalaryCalculation
Enter basic salary
4500
Gross salary=9000.0