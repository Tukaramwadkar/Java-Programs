import java.util.*;
public class MaximumNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int a=sc.nextInt();
		
		System.out.println("Enter second number");
		int b=sc.nextInt();
		
		System.out.println("Enter third number");
		int c=sc.nextInt();
		
		String result=(a>b && a>c)? (a+ "a is greater"):
		              (b>a && b>c)? (b+ "b is greater"):
					   (c+ "c is greater");
					 
		System.out.println(result);
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac MaximumNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java MaximumNumber
Enter first number
34
Enter second number
45
Enter third number
65
65c is greater