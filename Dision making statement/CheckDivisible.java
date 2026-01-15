// WAP to check wheather the number is divisible by 5 and 11  or not.

import java.util.*;
public class CheckDivisible
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		if(num%5==0 && num%11==0)
		{
		System.out.println("Number is divisible by 5 and 11");
		}
		else
		{
		System.out.println("Number is not divisible");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac CheckDivisible.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckDivisible
Enter number here
45
Number is not divisible

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckDivisible
Enter number here
50
Number is not divisible

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckDivisible
Enter number here
55
Number is divisible by 5 and 11