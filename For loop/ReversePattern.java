


public class ReversePattern
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print(" ");
			} 
			for(int k=4; k>=i; k--)
			{
				System.out.print("*");
			}
			System.out.println();
			
		}
	}
}
		
		
//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java ReversePattern.java
 ****
  ***
   **
    *