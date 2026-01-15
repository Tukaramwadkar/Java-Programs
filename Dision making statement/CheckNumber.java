//WAP to ckeck the number is negative, positive or zero
import java.util.*;
public class CheckNumber
{
	public static void main(String[]x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here:");
		int num=sc.nextInt();
		
		if (num>0)
		{
		System.out.println("Number is positive");
		}
		else if(num<0)
		{
		System.out.println("Number is Negative");
		}
		else
		{
		System.out.println("Number is Zero");
		}
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac CheckNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckNumber
Enter number here:
5
Number is positive

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckNumber
Enter number here:
0
Number is Zero

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CheckNumber
Enter number here:
-3
Number is Negative