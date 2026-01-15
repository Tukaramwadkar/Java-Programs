

public class PApp
{
	public static void main(String [] x)
	{
		for (int i=1; i<=6; i++)
		{
			for(int j=5; j>=i; j--)
			{
				System.out.print(" ");
			}
			for(int k=1; k<=i; k++)
			{
				System.out.print(" *");
			}
			System.out.println();
		}
	}
}	

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java PApp.java
      *
     * *
    * * *
   * * * *
  * * * * *
 * * * * * *
 

 
 