//Number full pyramid

public class NumberFullPyramidPattern
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=5-i;j++)
			{
				System.out.print(" ");
			}
			for(int j=1; j<=(2*i-1); j++)
			{
				System.out.print(j+"");
			}
			System.out.println();
		}
	}
}

// C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java NumberFullPyramidPattern
    1
   123
  12345
 1234567
123456789