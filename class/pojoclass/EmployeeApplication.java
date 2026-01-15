/*
Q2. Problem:
Create a POJO class Employee with fields: empId, name, basicSalary, hra, and da.
 Store details of 5 employees using an array of objects. Perform the following operations:
 
Calculate the gross salary for each employee (gross = basic + hra + da).
Find and display the employee with the maximum salary.
Print the details of employees whose salary is greater than the average salary of all 
employees.

*/

import java.util.*;
class Employee
{
	private int empId;
	private String name;
	private double basicSalary;
	private double hra;
	private double  da;
	
	public void setEmpId(int empId)
	{
		this.empId=empId;
	}
	public int getEmpId()
	{
		return empId;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setBSalary(double basicSalary)
	{
		this.basicSalary=basicSalary;
	}
	public double getBSalary()
	{
		return basicSalary;
	}
	
	public void setHra(double hra)
	{
		this.hra=hra;
	}
	public double getHra()
	{
		return hra;
	}
	
	public void setDA(double da)
	{
		this.da=da;
	}
	public double getDA()
	{
		return da;
	}
	public double getGrossSalary()
	{
		return basicSalary+hra+da;
	}
	
}

public class EmployeeApplication
{
	public static void main(String [] x)
	{
		Employee em[]=new Employee [3];
		for(int i=0;i<em.length; i++)
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Employee:   Id     Name   basicSalary   hra  da");
			em[i]=new Employee();     //Input Employee
			int id=sc.nextInt();
			String name=sc.next();
			
			double basicSalary=sc.nextDouble();
			double hra=sc.nextDouble();
			double da=sc.nextDouble();
			
			em[i].setEmpId(id);             //set 
			em[i].setName(name);
			em[i].setBSalary(basicSalary);
			em[i].setHra(hra);
			em[i].setDA(da);
		}
		//Display all Employee
		System.out.println("================================================");
		System.out.println("Id    Name       Bsalary      Hra       Da");
		double total=0;
		for(int i=0; i<em.length; i++)
		{
			System.out.println(em[i].getEmpId()+"    "+em[i].getName()+"    "+em[i].getBSalary()+"      "+em[i].getHra()+"   "+em[i].getDA()+"   "+em[i].getGrossSalary());
			
			total+=em[i].getGrossSalary();
		}
		Employee maxEmp=em[0];//find maximum salary employee
		for(int i=1; i<em.length; i++)
		{
			if(em[i].getGrossSalary()>maxEmp.getGrossSalary())
			{
				maxEmp=em[i];
			}
		}
		System.out.println("====================================================");
		System.out.println("Employee with Maximum Salary:");
		System.out.println(maxEmp.getEmpId()+" "+maxEmp.getName()+ "  Gross:" +maxEmp.getGrossSalary());

		double avg=total/em.length;
		System.out.println("Average Salary: "+avg);
		
		System.out.println("Employees with salary greater than average:");
		for(int i=0; i<em.length;i++)
		{
			if(em[i].getGrossSalary()>avg)
			{
			System.out.println(em[i].getEmpId()+" "+em[i].getName()+ " Gross:"+em[i].getGrossSalary());
			}
		}	
	}
}
			