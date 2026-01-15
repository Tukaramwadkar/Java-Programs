

public class PyramidPattern
{
	public static void main(String [] x)
	{
		for (int i=1; i<=6; i++)
		{
			for(int j=5; j>=i; j--)
			{
				if(j>=i)
				{
					System.out.print(" *");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}