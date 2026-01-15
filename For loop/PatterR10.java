
public class PatterR10
{
	public static void main(String [] x)
	{
		int n=9;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if((i==j || j==6-i) && (i==5 ||j==5))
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

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java PatterR10
*       *       *
  *     *     *
    *   *   *
      * * *
* * * * * * * * *
      * * *
    *   *   *
  *     *     *
*       *       *

*/