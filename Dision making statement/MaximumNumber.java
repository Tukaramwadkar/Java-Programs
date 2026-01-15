//Q17. Write a java program to find the maximum between two numbers. 


import java.util.*;
public class MaximumNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Integer here");
		int a=sc.nextInt();
		System.out.println("Enter Integer here");
		int b=sc.nextInt();
		
		if(a>b)
		{
		System.out.println(a+ " is miximum" );
		}
		else
		{
		System.out.println(b+ " is miximum");
		}
	}
}


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac MaximumNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MaximumNumber
Enter Integer here
45
Enter Integer here
43
45 is miximum