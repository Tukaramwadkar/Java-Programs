//Half Pyramid of number

public class HalfPyramidNumber
{
	public static void  main(String [] x)
	{
		for (int i=1; i<=6; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if(i<=j)
				{
					System.out.printf(" ");
				}
				else
				{
					System.out.printf("%d",j);
				}
				
			}
			System.out.printf("\n");
		}
	}
}

