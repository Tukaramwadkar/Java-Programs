/*
12. Find Factorial of a Number 
● Create a class FactorialCalculator with a method findFactorial to 
compute the factorial of a number. 
● Explanation: Focuses on iterative or recursive logic. 
*/

class FactorialCalculator
{
	void findFactorial(int num)
	{
		int fact=1;
		for(int i=1; i<=num; i++)
		{
			fact=fact*i;
		}
		System.out.println("factorial of number is " +fact);
	}
}
public class Q12
{
	public static void main(String [] x)
	{
		FactorialCalculator s1=new FactorialCalculator();
		int n;
		s1.findFactorial(5);
	}
}