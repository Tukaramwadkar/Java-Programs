// find first and last digit of number

import java.util.*;
public class FirstLastDigit
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int lastdigit=num%10;
		int firstdigit=num;
		
		while(firstdigit>=10)
		{
			firstdigit=firstdigit/10;
			
		}
		System.out.println("the last digit is:" +lastdigit+ "and firstdigit is:" +firstdigit);
	}
}	

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac FirstLastDigit.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java FirstLastDigit
Enter number here
234
the last digit is:4and firstdigit is:2