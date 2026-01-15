//Sum of digit

import java.util.*;
public class SumDigit
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int sum=0;
		while(num!=0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		System.out.println("Sum of digit are"  +sum);
	}
}
	
//output

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac SumDigit.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java SumDigit
Enter number here
2334
Sum of digit are12