//Q46. Pooja would like to withdraw X $US from an ATM. The cash machine will only 
//accept the transaction if X is a multiple of 5, and Pooja's account balance has 
//enough cash to perform the withdrawal transaction (including bank charges).
// For each successful withdrawal the bank charges 0.50 $US. 
//Calculate Pooja's account balance after an attempted transaction

import java.util.*;
public class AtmTransaction1
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int X=sc.nextInt();
		double y=sc.nextInt();
		
		if(X%5==0 && X+0.50 <=y)
		{
		y=y-X-0.50;
		}
		
		System.out.println(y);
	}
}
