



public class Pattern1
{
	public static void main(String [] x)
	{
		for(int i=1; i<=4; i++)
		{
			for(int j=1; j<=4-i; j++)
			{
				System.out.print("_");
			}
			for(int k=1; k<=i; k++)
			{
				System.out.print("*");
			}
			System.out.println();
			
		}
	}
}
		
		
//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java Pattern1.java
___*
__**
_***
****