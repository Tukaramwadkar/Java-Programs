import java.util.*;
public class ProfitLoss
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Cost price:");
		int cost=sc.nextInt();
		
		System.out.println("Enter Selling price:");
		int sell=sc.nextInt();
		
		String result=(cost<sell)? "it is Profit:" +(sell-cost):
						(cost>sell)? "it is loss:" +(cost-sell): "No profit, No Loss.";
						 
						
		System.out.println(result);
	}
	
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac ProfitLoss.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java ProfitLoss
Enter Cost price:
200
Enter Selling price:
250
it is Profit:50

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java ProfitLoss
Enter Cost price:
300
Enter Selling price:
230
it is loss:70

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java ProfitLoss
Enter Cost price:
400
Enter Selling price:
400
No profit, No Loss.