

public class PatternRevision
{
	public static void main(String [] x)
	{
		
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=i; j++)
			{
				if(i>=2 && j<=i-1)
				{
					System.out.print(" ");
				}
				else
				{
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
}

/*
	
C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java PatternRevision
*
 *
  *
   *
    *
*/

		