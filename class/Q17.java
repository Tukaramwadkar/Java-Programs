/*
17. Calculate Sum of Digits 
● Create a class DigitSumCalculator with a method calculateSum that 
computes the sum of digits of a number. 
● Explanation: Practices loops for digit extraction.
*/

class DigitSumCalculator
{
	void calculateSum(int num)
	{
		int sum=0;
		
		while(num>0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		System.out.println("sum of digit is " +sum);
	}
}
public class Q17
{
	public static void main(String [] x)
	{
		DigitSumCalculator d1=new DigitSumCalculator();
		d1.calculateSum(2345);
	}
}