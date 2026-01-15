

public class PyramidAPP
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1;j<=0; j++)
			{
				if(j>=6-i && j<=4+i)
				{
					System.out.printf("%d", i);
				}
				else
				{
					System.out.println( );
				}
			}
			System.out.println("\n");
		}
	}
}