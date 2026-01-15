/*
7. Implement Voting Eligibility 
● Create a class Voter with a method isEligible that checks if a person 
(age provided) is eligible to vote. 
● Explanation: Introduces basic logical validation.
*/
import java.util.*;
class Voter
{
	void isEligible(int age)
	{
		if(age>=18)
		{
			System.out.println("Eligible to vote");
		}
		else
		{
			System.out.println("Not Eligible to vote");
		}
	}
}
public class Q7
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter age");
		int age=sc.nextInt();
		
		Voter c1=new Voter();
		c1.isEligible(age);
	}
}
	
		