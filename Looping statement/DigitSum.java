//calculate a sum of digit

import java.util.*;
public class DigitSum
{
	public static void main (String [] x)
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
		System.out.println("Sum of digit" +sum);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac DigitSum.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java DigitSum
Enter number here
123
Sum of digit6

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java DigitSum
Enter number here
234
Sum of digit9