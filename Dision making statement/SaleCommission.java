//Q39. Calculate commission based on sales amount:
// ● Input: Sales amount
// ● Logic: 
//○ Sales < 5000 → 2% commission 
//○ Sales > 10000 → 10% commission 
//● Output: Display commission amount. 



import java.util.*;
public class SaleCommission
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Sales amount here:");
		double sales=sc.nextDouble();
		
		double commission;
		
		if(sales<5000)
		{
		commission=sales*0.02;
		}
		else if(sales<=10000)
		{
		commission=sales*0.05;
		}
		else
		{
		commission=sales*0.10;
		}
		
		System.out.println("Commission amount: Rs" +commission);
	}
}
	
	
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac SaleCommission.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java SaleCommission
Enter Sales amount here:
6000
Commission amount: Rs300.0

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java SaleCommission
Enter Sales amount here:
900000
Commission amount: Rs90000.0