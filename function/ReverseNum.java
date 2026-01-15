// 6. Reverse a Number 
// ○ Write a function reverseNumber(int n) that returns the reverse of a given 
 //   number. 
// ○ Example: Input 456 → Output: 654. 

public class ReverseNum
{
	public static void main (String [] x)
	{
		int n=4116;
		int result=reverseNumber(n);
		System.out.println("Reverse number is " +result);
	}
	public static int reverseNumber(int n)
	{
		int rev=0;
		while(n!=0)
		{
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		return rev;
	}
}