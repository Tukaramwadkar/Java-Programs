/*
7. Student Grade Evaluation
Task:
 Create a Student class with fields: name, marks, and subject.
 In the main method:
Create a Student object.
Check if the student has passed or failed the subject (passing marks >= 40) and print the result.
Explanation:
 This task involves condition checking and field manipulation.
*/

import java.util.*;
class Student
{
	private String name;
	private int marks;
	private String subject;
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setMarks(int marks)
	{
		this.marks=marks;
	}
	public int getMarks()
	{
		return marks;
	}
	
	public void setSubject(String subject)
	{
		this.subject=subject;
	}
	public String getSubject()
	{
		return subject;
	}
	public String getResult()
	{
		if(marks>=40)
		{
			return "passed";
		}
		else
		{
			return "Failed";
		}
	}
}

public class StudentGradeApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		Student s1[]=new Student[4];
		
		for(int i=0; i<s1.length; i++)
		{
			System.out.println("Enter Student: Name   Marks   Subject");
			s1[i]=new Student();
			String name=sc.nextLine();
			int marks=sc.nextInt();
			sc.nextLine();
			String subject=sc.nextLine();
			
			s1[i].setName(name);
			s1[i].setMarks(marks);
			s1[i].setSubject(subject);
		}
		System.out.println("-----------------------------------------");
		System.out.println("Name   Marks   Sujects   Result");
		for(int i=0; i<s1.length; i++)
		{
			System.out.println(s1[i].getName()+"       " +s1[i].getMarks()+ "      " +s1[i].getSubject()+"      " +s1[i].getResult());
		}
	}
}
		
	