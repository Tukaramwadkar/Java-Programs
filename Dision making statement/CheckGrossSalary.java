

import java.util.*;
public class CheckGrossSalary
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter basic salary");
		double basicsalary=sc.nextDouble();
		
		double hra,da,grossSalary;
		
		if(basicsalary<=10000)
		{
			hra=basicsalary*0.2;
			da= basicsalary*0.8;
		}
		else if(basicsalary<=20000)
		{
			hra=basicsalary*0.25;
			da=basicsalary*0.9;
		}
		else
		{
			hra=basicsalary*0.3;
			da=basicsalary*0.95;
		}
		
		grossSalary=basicsalary+hra+da;
		
		System.out.println("Gross Salary" +grossSalary);
	}
}
			