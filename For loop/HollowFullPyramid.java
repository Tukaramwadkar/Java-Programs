// Hollow Hollow Full  pyramid

public class HollowFullPyramid
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=i; j<5; j++)
			{
				System.out.print(" ");
			}
			
			for(int k=1; k<=i; k++)
			{
				if(k==1 || k==i || i==5)
				{
					System.out.print(k+  " ");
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
		