// Employee 

import java.util.*;
class Employee
{
	private int id;
	private String name;
	private String department;
	
	public void setId(int id)
	{
		this.id=id;
	}
	public int getId()
	{
		return id;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setDepartment(String department)
	{
		this.department=department;
	}
	public String getDepartment()
	{
		return department;
	}
}


public class EmployeeApp
{
	public static void main(String [] x)
	{
		Employee em[]=new Employee[4];
		for(int i=0; i<em.length; i++)
		{
			em[i]=new Employee();
			System.out.println("Enter Employee: Id   Name   Department");
		
			Scanner sc=new Scanner(System.in);
			int id=sc.nextInt();
			String name=sc.nextLine();
			sc.nextLine();
			String department=sc.nextLine();
		
			em[i].setId(id);
			em[i].setName(name);
			em[i].setDepartment(department);
		}
		System.out.println("Display all Details");
		for(int i=0; i<em.length;i++)
		{
			System.out.println(em[i].getId()+ " "+em[i].getName()+ " "+em[i].getDepartment());
		}
	}
}