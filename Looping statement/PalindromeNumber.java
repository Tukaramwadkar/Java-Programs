// check number is palindrome

import java.util.*;
 public class PalindromeNumber 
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
			System.out.println("number is palindrome" +original);
		}
		else
		{
			System.out.println("number is not palindrome");
		}
	}
}
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac PalindromeNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PalindromeNumber
Enter number here
121
number is palindrome121

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PalindromeNumber
Enter number here
12321
number is palindrome12321

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PalindromeNumber
Enter number here
122
number is not palindrome