import java.util.*;

public class MinimumNumberThree
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int num1=sc.nextInt();
		
		System.out.println("Enter second number:");
		int num2=sc.nextInt();
		
		System.out.println("Enter third number:");
		int num3=sc.nextInt();
		
		String result=(num1<num2 && num1<num3)? 
						(num1+ "number is minimum")
						:(num2<num1 && num2<num3)? 
						(num2+ "number is minimum")
						:(num3+ "is minimum");
		
		System.out.println(result);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java MinimumNumberThree
Enter first number:
8
Enter second number:
9
Enter third number:
3
3is minimum