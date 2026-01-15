//print factorial of given number

import java.util.*;
public class FactorialNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int i=1;
		int fact=1;
		while(i<=num)
		{
			fact=fact*i;
			i++;
		}
		System.out.println("factorial of " +num+ "is:" +fact);
	}
}


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac FactorialNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java FactorialNumber
Enter number here
6
factorial of 6is:720