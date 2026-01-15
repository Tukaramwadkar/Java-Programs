// check number is palindrome or not

import java.util.*;
public class PalindromeNum
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		int original=num;
		
		int rev=0;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		if(original==rev)
		{
			System.out.println("number palindrome" +rev);
		}
		else
		{
			System.out.println("number is not palindrome");
		}
	}
}
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac PalindromeNum.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PalindromeNum
Enter number here
121
number palindrome121

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PalindromeNum
Enter number here
231
number is not palindrome