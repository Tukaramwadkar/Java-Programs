// Hollow Half pyramid

public class HollowHalfPyramid
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=i; j++)
			{
				if(j==1)
				{
					System.out.print( j );
				}
				else if(j==i)
				{
					System.out.print( j );
				}
				else if(i==5)
				{
					System.out.print( j );
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}



/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac HollowHalfPyramid.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java HollowHalfPyramid
1
12
1 3
1  4
12345 */