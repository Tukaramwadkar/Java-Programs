import java.util.*;
public class EqualInteger
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Firts integer number:");
		int A=sc.nextInt();
		
		System.out.println("Enter second integer number:");
		int B=sc.nextInt();
		
		String result=(A==B)? " A is Equal to B ": " Not Equal";
		
		System.out.println(result);
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac EqualInteger.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java EqualInteger
Enter Firts integer number:
4
Enter second integer number:
4
 A is Equal to B

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java EqualInteger
Enter Firts integer number:
5
Enter second integer number:
2
 Not Equal