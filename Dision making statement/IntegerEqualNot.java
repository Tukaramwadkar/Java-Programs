// Q13. Write a java program to accept two integers and check whether they are equal or not. 

import java.util.*;
public class IntegerEqualNot
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Integer here");
		int a=sc.nextInt();
		System.out.println("Enter Integer here");
		int b=sc.nextInt();
		
		if(a==b)
		{
		System.out.println("Integer are equal");
		}
		else
		{
		System.out.println("Integer are not eqaul");
		}
	}
}

//output

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac IntegerEqualNot.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java IntegerEqualNot.java
Enter Integer here
4
Enter Integer here
4
Integer are equal

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java IntegerEqualNot.java
Enter Integer here
6
Enter Integer here
4
Integer are not eqaul