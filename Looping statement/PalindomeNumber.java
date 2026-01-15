// check number is palindrome

import java.util.*:
 public class PalindromeNumber 
 {
	public syatic void main(String [] x)
	{
		Scanner sc=new Scanner(System.in)
		System.out.println("Enter number here")
		int num=sc.nextInt();
		int original=num;
		
		int rev=o;
		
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
			