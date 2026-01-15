//4. Write a program to check whether a given number is a palindrome using recursion.

public class CheckPalindrome
{
	public static void main(String [] x)    //main method
	{
		int num=147;
		if(isPalindrome(num))
		{
			System.out.println(num+ "is a palindrome");
		}
		else
		{
			System.out.println(num+ " is not a palindrome");
		}
		
	}
	
	//function to reverse number using recursion
	static int reverse(int num, int rev)
	{
		if(num==0)
		{
			return rev;
		}
		return reverse(num/10, rev*10+num%10);
	}
	
	//reverse method
	static boolean isPalindrome(int num)
	{
		int reversed=reverse(num,0);
		return num==reversed;
	}
}