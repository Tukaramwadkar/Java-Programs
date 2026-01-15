import java.util.*;

public class MiximumNumberTwo
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int num1=sc.nextInt();
		
		System.out.println("Enter second number:");
		int num2=sc.nextInt();
		
		String result=(num1>num2)? 
						(num1+ "number is maximum")
						:(num2>num1)? 
						(num2+ "number is maximum")
						:"Both number are equal";
		
		System.out.println(result);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java MiximumNumberTwo
Enter first number:
6
Enter second number:
6
Both number are equal
