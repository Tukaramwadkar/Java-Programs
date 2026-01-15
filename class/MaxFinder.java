/*
6. Find the Maximum of Three Numbers 
● Create a class MaxFinder with a method findMax that returns the 
largest of three numbers. 
● Explanation: Enhances problem-solving using conditional statements.
*/

/*
class MaxFinder
{
	void findMax(int a, int b, int c)
	{
		if(a>=b && a>=c)
		{
			System.out.println(a+ " is largest number");
		}
		else if(b>=a && b>=c)
		{
			System.out.println(b+ " is largest number");
		}
		else
		{
			System.out.println(c+ " is largest number");
		}
		
	}
}
public class Q6
{
	public static void main(String [] x)
	{
		MaxFinder s1=new MaxFinder();
		s1.findMax(10,20,30);
	}
}
*/


public class MaxFinder
{
	public int findMax(int a, int b, int c)
	{
		int max;
		if(a>=b && a>=c)
		{
			max=a;
		}
		else if(b>=a && b>=c)
		{
			max= b;
		}
		else
		{
			max= c;
		}
		
		return max;
	}

	public static void main(String [] x)
	{
		MaxFinder s1=new MaxFinder();
		int num1=24,num2=34,num3=67;
		int result=s1.findMax(num1,num2,num3);
		System.out.println("the maximum number is " +result);
	}
}
	