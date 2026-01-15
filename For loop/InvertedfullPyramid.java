

public class InvertedfullPyramid
{
	public static void main(String [] x)
	{
		for (int i=1; i<=5; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if(j<=10-i && j>=i)
				{
					System.out.print("* ");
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


/*C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac InvertedfullPyramid.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java InvertedfullPyramid
* * * * *
 * * * *
  * * *
   * *
    * */