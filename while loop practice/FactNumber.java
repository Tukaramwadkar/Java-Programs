// factorial of number 

public class FactNumber 
{
	public static void  main(String [] x)
	{
		int n=5, fact=1,  i=1;
		
		while(i<=n)
		{
			fact=fact*i;
			i++;
			
		}
		System.out.println(fact);
	}
}