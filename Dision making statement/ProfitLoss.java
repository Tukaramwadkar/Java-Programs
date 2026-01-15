//WAP to enter cost and selling price and print profit and loss
import java.util.*;
public class ProfitLoss
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter cost price here");
		int cost=sc.nextInt();
		
		System.out.println("Enter Selling price here");
		int selling=sc.nextInt();
		
		if (cost<selling)
		{
		System.out.println("You have profit");
		}
		else
		{
		System.out.println("You have Loss");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac ProfitLoss.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java ProfitLoss
Enter cost price here
500
Enter Selling price here
550
You have profit

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java ProfitLoss
Enter cost price here
400
Enter Selling price here
300
You have Loss
