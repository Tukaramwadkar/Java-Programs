//hollow square

public class HollowSquarePattern 
{
	public static void main(String [] x)
	{
		
		for(int i=1; i<=4; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if(i==1 || i==4 || j==1 || j==3 || j==5){
					System.out.printf("  *");
				}
				else
				{
					System.out.printf(" ");
				}
				
			}
			
			System.out.println();
		}
	}
}