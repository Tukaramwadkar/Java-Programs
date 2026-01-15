import java.util.*;
public class EOAPP
{
	public static void main(String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number form keyboard");
		int no=sc.nextInt();
		
		if (no%2==0)
		{
		System.out.println("Number is even");
		}
		else
		{
		System.out.println("Number is ODD");
		}
	}
}

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac EOAPP.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EOAPP
Enter number form keyboard
5
Number is ODD

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EOAPP
Enter number form keyboard
7
Number is ODD

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EOAPP
Enter number form keyboard
34
Number is even
