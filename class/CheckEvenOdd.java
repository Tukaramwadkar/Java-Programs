/*
4. Check Even or Odd 
● Create a class NumberChecker with a method isEven that checks if a 
number is even or odd. 
● Explanation: Focuses on using modulus operator in logic. 
*/

class NumberChecker
{
	int a;
	void isEven(int x)
	{
		a=x;
	}
	void check()
	{
		if(a%2==0)
		{
			System.out.println("number is even");
		}
		else
		{
			System.out.println("number is odd");
		}
	}
}
public class CheckEvenOdd
{
	public static void main(String [] x)
	{
		NumberChecker c1=new NumberChecker();
		int a;
		c1.isEven(9);
		c1.check();
	}
}