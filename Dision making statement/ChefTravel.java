//Q44. The chef has to travel to another place. For this, he can avail 
//any one of two cab services. 
//        The first cab service charges XX rupees. 
//       The second cab service charges YY rupees. 
//The chef wants to spend the minimum amount of money. Which cab service should the Chef take? 



import java.util.*;
public class ChefTravel
{
	public static void main(String [] x)
	{
	
		Scanner sc=new Scanner(System.in);
		int T=sc.nextInt();
		
		for(int i=0; i<T; i++)
		{
		int X=sc.nextInt();
		int Y=sc.nextInt();
		
		if(X<Y)
		{
		System.out.println("First");
		}
		else if(X>Y)
		{
		System.out.println("Second");
		}
		else
		{
		System.out.println("Any");
		}
		}
	}
}