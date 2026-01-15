import java.util.*;

public class MinimumNumber
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int num1=sc.nextInt();
		
		System.out.println("Enter second number:");
		int num2=sc.nextInt();
		
		String result=(num1<num2)? 
						(num1+ "number is minimum")
						:(num1>num2)? 
						(num2+ "number is minimum")
						:"Both number are equal";
		
		System.out.println(result);
	}
}
		

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac MinimumNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java MinimumNumber
Enter first number:
5
Enter second number:
7
5number is minimum