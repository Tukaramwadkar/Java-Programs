// 5. Sum of Digits 
// ○ Write a function sumOfDigits(int n) that calculates and returns the sum 
// of digits of a given number. 
// ○ Example: Input 123 → Output: 6.

public class SumDigits
{
	public static void main(String [] x)
	{
		int n=145;
		int result=sumOfDigits(n);
		System.out.println("sum of digits are "+result);
	}
	public static int sumOfDigits(int n)
	{
		int sum=0;
		while(n!=0)
		{
			int digit=n%10;
			sum=sum+digit;
			n=n/10;
		}
		return sum;
	}
}

