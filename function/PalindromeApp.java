// 4. Write a function to check if a given number is a palindrome number.

public class PalindromeApp
{
	/*
	public static void main(String [] x)
	{
		int num=120;
		isPalindrome(num);
	}
	static void isPalindrome(int num)
	{
		int rev=0;
		int temp=num;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
			
			
		}
		if(rev==temp)
			{
				System.out.println("number is palindrome");
			}
			else
				System.out.println("number is not palindrome");
	}
}
*/

	public static void main(String [] x)
	{
		int num=1221;
		int original=num;
		int res=isPalindrome(num);
		if(res==original)
			{
				System.out.println("number is palindrome");
			}
		else
			System.out.println("number is not palindrome");
	}
	static int isPalindrome(int num)
	{
		int rev=0;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
			
			
		}
		return rev;
		
	}
}


