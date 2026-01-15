import java.util.*;
public class FindMiddleNumber
{
	public static void main(String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int a=sc.nextInt();
		
		System.out.println("Enter second  number");
		int b=sc.nextInt();
		
		System.out.println("Enter third number");
		int c=sc.nextInt();
		
		int middle=(a>b)
					?(a<c?a:(b>c?b:c))
					:(b<c?b:(a>c?a:c));
		
		System.out.println("Middle vlue is" +middle);
	}
}
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac FindMiddleNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java FindMiddleNumber
Enter first number
11
Enter second  number
23
Enter third number
21
Middle vlue is21