// inverted half pyramid

public class HalfPyramid
{
	public static void  main(String [] x)
	{
		for (int i=1; i<=6; i++)
		{
			for(int j=1; j<=6; j++)
			{
				if(i<=j)
					System.out.printf("*");
			}
			System.out.printf("\n");
		}
	}
}

/* 
C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac HalfPyramid.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java HalfPyramid
******
*****
****
***
**
* */