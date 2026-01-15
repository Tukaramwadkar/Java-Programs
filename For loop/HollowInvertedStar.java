

public class HollowInvertedStar
{
	public static void main(String [] x)
	{
		for(int i=6; i>=1; i--)
		{
			for(int j=1; j<=i; j++)
			{
				if(j==1 || j==6-i){
					System.out.print("*");
				}else{
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
	}
}