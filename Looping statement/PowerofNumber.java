//power of number

import java.util.*;
public class PowerofNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter base number");
		int base=sc.nextInt();
			
		System.out.println("Enter Exponent number");
		int Exponent=sc.nextInt();
		int i=1;
		int result=1;

		while(i<=Exponent)
		{
			result=result*base;
			i++;
		}
		System.out.printf("power of:" +base+ "is " +Exponent+ "=" +result);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac PowerofNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PowerofNumber
Enter base number
3
Enter Exponent number
4
power of:3is 4=81