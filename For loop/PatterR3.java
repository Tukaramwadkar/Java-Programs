

public class PatterR3
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=i; j<=5; j++)
			{
				System.out.print("  ");
			}
			for(int j=1; j<=i; j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
		
/*
C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java PatterR3
          *
        * *
      * * *
    * * * *
  * * * * *
  
  */
  