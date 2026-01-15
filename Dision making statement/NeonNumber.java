//Q21. Write a java program to check whether a number is neon or not.        
//Q.21 Write a java program to check whether a number is neon or not.        

import java.util.*;
public class NeonNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int square=num*num;
		
		int a=square%10;
		int b=square/10;
		
		int sum=a+b;
		
		if(sum==num)
		{
		System.out.println("Number is neon");
		}
		else
		{
		System.out.println("Number is not neon");
		}
	}
}


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statementjavac NeonNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statementjava NeonNumber
Enter number here
9
Number is neon

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statementjava NeonNumber
Enter number here
5
Number is not neon