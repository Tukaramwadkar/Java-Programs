//Inverted Number Half Pyramid

public class InvertedNumberHalfPyramid
{
	public static void main(String [] x)
	{
		for(int i=5; i>=1; i--)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}


C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java InvertedNumberHalfPyramid
1 2 3 4 5
1 2 3 4
1 2 3
1 2
1