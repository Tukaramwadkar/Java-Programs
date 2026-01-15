// Inverted Full Pyramid

public class InvertedFullPyramidpattern
{
	public static void main (String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=9; j++)
			{
				if(j<=10-i &&  j>=i)
				{
					System.out.print("*");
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
			
			
/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac InvertedFullPyramidpattern.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java InvertedFullPyramidpattern
*********
 *******
  *****
   ***
    * */