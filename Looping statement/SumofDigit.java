//sum of first and last digit of number

import java.util.*;
public class SumofDigit  //(firts and last digit)
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int number=sc.nextInt();
		
		int lastDigit=number%10;
		int firstDigit=number;
	
		
		while(firstDigit>=10)
		{
			firstDigit=firstDigit/10;
			
		}
		int sum=firstDigit+lastDigit;
		System.out.println("the first digit is=" +firstDigit);
		System.out.println("the last digit is=" +lastDigit);
		System.out.println("the sum of first and last digit =" +sum);
	}
}


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac SumofDigit.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java SumofDigit
Enter number here
2344
the first digit is=2
the last digit is=4
the sum of first and last digit =6