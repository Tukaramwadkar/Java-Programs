//inverted Right-Angle Tringle

public class RightAnglePattern
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=5; j>=i; j--)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}



//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>javac RightAnglePattern.java

C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java RightAnglePattern
*****
****
***
**
*