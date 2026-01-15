//find factor of number

import java.util.*;
public class NumberFactor
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number here");
		int num=sc.nextInt();
		
		int i=1;
		int fact=1;
		
		while(i<=num)
		{
			fact=fact*i;
			i++;
		}
		System.out.println("factorial are " +fact);
	}
}
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac NumberFactor.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java NumberFactor
enter number here
4
factorial are 24

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java NumberFactor
enter number here
5
factorial are 120