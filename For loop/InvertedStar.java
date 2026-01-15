

public class HollowInvertedStar
{
	public static void main(String [] x)
	{
		for(int i=6; i>=1; i--)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print("*");
				if(i>=1 && j<=6)
					System.out.print("");
			}
			System.out.println("");
		}
	}
}