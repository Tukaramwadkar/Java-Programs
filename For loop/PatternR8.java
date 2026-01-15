

public class PatternR8
{
	public static void main(String [] x)
	{
	
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=i;j++)
			{
				if(i==5 || j==1 || i==j)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}

/*
C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java PatternR8
*
* *
*   *
*     *
* * * * *
*/