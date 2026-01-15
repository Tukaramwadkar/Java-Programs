// Inverted half pyramid

public class InvertedHalfPyramid
{
	public static void  main(String [] x)
	{
		for (int i=5; i>=1; i--)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.printf(j+ " ");
			}
			System.out.println();
		}
	}
}


/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac InvertedHalfPyramid.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java InvertedHalfPyramid
1 2 3 4 5
1 2 3 4
1 2 3
1 2
1 */