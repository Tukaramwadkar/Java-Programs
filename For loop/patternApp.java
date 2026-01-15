public class patternApp
{
	public static void main(String [] x)
	{
		for (int i=1; i<=5;i++)
		{
			for(int j=4; j>=i; j--)
			{
				System.out.print("_");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=1; i<=4; i++)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print("_");
			}
			for(int k=4; k>=i;k--)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
		
//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java patternApp.java
____*
___**
__***
_****
*****
_****
__***
___**
____*