// 9. Palindrome Check (Number or String) 
// ○ Write a function isPalindrome(int n) that checks whether a number is 
//palindrome or not. 
// ○ Example: Input 121 → true.

public class CheckPalindrome
{
	public static void main(String [] x)
	{
		int n=121;
		int original=n;
		boolean isPal=isPalindrome(n);
		System.out.println(isPal ? "number is palindrome": "number is not palindrome");
	}
	public static boolean isPalindrome(int n)
	{
		int original=n;
		int rev=0;
		while(n!=0)
		{
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		return rev==original;
	}
}
			