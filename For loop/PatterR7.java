

public class PatterR7
{
	public static void main(String [] x)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==j || j==6-i)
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

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java PatterR7
*       *
  *   *
    *
  *   *
*       *
*/