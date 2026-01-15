//Write a java program to cheak whether a number is even or odd


import java.util.*;
public class EvenOdd
{
	public static void main(String[]x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here:");
		int num=sc.nextInt();
		
		if  (num%2==0)
		{
		System.out.println("Number is Even");
		}
		else
		{
		System.out.println("Number is Odd");
		}
	}
}

//output
C:\Users\Tukaram Wadkar>cd C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac EvenOdd.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EvenOdd
Enter number here:
45
Number is Odd

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EvenOdd
Enter number here:
23
Number is Odd

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EvenOdd
Enter number here:
40
Number is Even