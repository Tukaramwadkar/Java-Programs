

public class InvertedHollowpyramid
{
	public static void  main(String [] x)
	{
		for (int i=4; i>=1; i--)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.printf(j+ " ");
			}
			System.out.println();
		}
	}
}