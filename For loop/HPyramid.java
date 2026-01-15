//half pyramid

public class HPyramid
{
	public static void  main(String [] x)
	{
		for (int i=1; i<=7; i++)
		{
			for(int j=1; j<=i; j++)
			{
				if(i<=j)
				{
					System.out.printf(" ");
				}
				else
				{
					System.out.printf("*");
				}
				
			}
			System.out.printf("\n");
		}
	}
}