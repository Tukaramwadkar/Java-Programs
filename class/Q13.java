/*
13. Find Power of a Number 
● Create a class PowerCalculator with a method power that calculates 
base raised to an exponent. 
● Explanation: Demonstrates looping or recursion.
*/

class PowerCalculator
{
	void power(int base, int exponent)
	{
		int result=1;
		for(int i=1; i<=exponent;i++)
		{
			result*=base;
		}
		System.out.println("base is "  +base+ " or exponent "+exponent+ " power is= " +result);
	}
}
public class Q13
{
	public static void main(String [] x)
	{
		PowerCalculator s1=new PowerCalculator();
		int base; 
		int exponent;
		s1.power(2,5);
	}
}
