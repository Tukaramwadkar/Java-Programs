// Butterfly pattern printing

public class ButterflyPattern
{
	public static void main(String [] x)
	{
		for(int i=1; i<=10; i++)
		{
			for(int j=1; j<=10; j++)
			{
				if(j<=6-i)
				{
					System.out.print("*");
				}
				else if(j>=5+i  &&  i<=5)
				{
					System.out.print("*");
				}
				else if(j<=i-5){
					System.out.print("*");
				}
				else if(j>=16-i && i>4){
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
	}
}


/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac ButterflyPattern.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java ButterflyPattern
**********
****  ****
***    ***
**      **
*        *
*        *
**      **
***    ***
****  ****
********** */