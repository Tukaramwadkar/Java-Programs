/*Q1. Problem:
Create a POJO class Student with fields: rollNo, name, marks[] (array of 3 subjects).
 Store data for 5 students using an array of objects. Perform the following operations:
Calculate the total marks of each student.
Find the student with the highest average marks.
Display the list of students who have failed in any subject (marks < 35).
Explanation:
This problem tests array of objects, iteration inside objects, and conditional checks. 
You practice object encapsulation (POJO) and multiple computations.
*/

import java.util.*;
class Student
{
	private int rollNo;
	private String name;
	private int marks[];
	
	public void setRollNo(int rollNo)
	{
		this.rollNo=rollNo;
	}
	public int getRollNo()
	{
		return rollNo;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setMarks(int []marks)
	{
		this.marks=marks;
	}
	public int[] getMarks()
	{
		return marks;
	}
	
	public int getTotalMarks()
	{
		int total=0;
		for(int i=0; i<marks.length;i++)
		{
			total=total+marks[i];
		}
		return total;
	}
	public double getAverage()
	{
		return getTotalMarks()/3.0;
	}
	
	public boolean hasfailed()
	{
		for(int i=0;i<marks.length; i++)
		{
			if(marks[i]<=35)
			{
				return true;
			}
		}
		return false;
	}
	public void display()
	{	
		System.out.print("RollNo:" +rollNo+ " Name: " +name+ " Marks: ");
		for(int i=0; i<marks.length; i++)
		{
			System.out.println(marks+ " ");
		}
		System.out.println("| Total: " +getTotalMarks()+ "Avg:" +getAverage());
	}
}
public class StudentMarksApp
{
	public static void main(String [] x)
	{
		Student students[]=new Student[3];
		for(int i=0;i<students.length; i++)
		{
			System.out.println("Enter Student:  RollNo      Name    Marks of 3 sub");
			Scanner sc=new Scanner(System.in);
			students[i]=new Student();
			int rollNo=sc.nextInt();
			String name=sc.next();
		
			int [] marks=new int[3];
			for(int j=0;j<3; j++)
			{
				marks[j]=sc.nextInt();
			}
			students[i].setRollNo(rollNo);
			students[i].setName(name);
			students[i].setMarks(marks);
		}
		System.out.println("Total marks of each student:");
		for(int i=0; i<students.length;i++)
		{
			System.out.println(students[i].getName()+": " +students[i].getTotalMarks());
		}
		
		double maxAverage=0;
		Student topStudent;
		for(int i=0; i<students.length;i++)
		{
			double avg=students[i].getAverage();
			if(avg>maxAverage)
			{
				maxAverage=avg;
				topStudent=students[i];
			}
		}
		System.out.println("Students with failed in any subject:");
		for(int i=0; i<students.length; i++)
		{
			if(students[i].hasfailed())
			{
				System.out.println(students[i].getName());
			}
		}
	}
}
		
	
			
			