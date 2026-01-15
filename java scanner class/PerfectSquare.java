import java.util.*;
public class PerfectSquare
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here:");
		int num =sc.nextInt();
		double sqrt=Math.sqrt(num);
		
		String str=(sqrt==(int)sqrt)? "Perfect square": "Not perfect square";
		
					   
		System.out.println(str);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java PerfectSquare
Enter number here:
4
Perfect square

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java PerfectSquare
Enter number here:
7
Not perfect square