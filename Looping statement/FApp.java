//factorial of any number

public class FApp
{
	public static void main(String [] x)
	{
		int num=5;
		int fact=1;
		int i=1;
		
		while(i<=num)
		{
			fact=fact*i;
			i++;
		}
		System.out.println("Factor of " +num+ "is"  +fact);
		
	}
}