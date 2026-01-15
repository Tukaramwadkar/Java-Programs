// calculate product of digit

import java.util.*;
public class ProductDigit
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int product=1;
		
		while(num!=0)
		{
			int digit=num%10;
			product=product*digit;
			num=num/10;
		}
		System.out.println("Product of digit are" +product);
	}
}
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac ProductDigit.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java ProductDigit
Enter number here
23
Product of digit are6

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java ProductDigit
Enter number here
123
Product of digit are6

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java ProductDigit
Enter number here
234
Product of digit are24