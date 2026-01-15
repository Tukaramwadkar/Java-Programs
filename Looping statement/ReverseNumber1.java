//print number in reverse

import java.util.*;
public class ReverseNumber1
{
	public static void main(String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number here");
		int num=sc.nextInt();
		
		int rev=0;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		System.out.println("Reverse number are"  +rev);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac ReverseNumber1.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java ReverseNumber1
enter number here
123
Reverse number are321

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java ReverseNumber1
enter number here
234
Reverse number are432