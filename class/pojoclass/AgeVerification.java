/*
3. Person Age Verification
Task:
 Create a Person class with fields: name and age.
 In the main method:
Create a Person object.
Check if the person is eligible to vote (age >= 18) and print the result.
Explanation:
 This demonstrates condition checking using instance variables.
*/
import java.util.*;
class Person
{
	private String name;
	private int age;
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
	public int getAge()
	{
		return age;
	}
}
public class AgeVerification
{
	public static void main(String [] x)
	{
		Person p1=new Person();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name or age");
		String name=sc.nextLine();
		int age=sc.nextInt();
		
		p1.setName(name);
		p1.setAge(age);
		
		System.out.println(p1.getName()+" " +p1.getAge()+" ");
		
		if(p1.getAge()>=18)
		{
			System.out.println("Eligible to vote");
		}
		else
		{
			System.out.println("not eligible to voting");
		}
	}
}
	