//2, 729, 4,512,6,343,8,216,10,125,12,64,14,27,16,8,18,1

public class SeriesApp
{
	public static void main(String [] x)
	{
		int n=2;
		int cube=9;
		for(int i=1; i<=9;i++)
		{
			System.out.print(n+ " ");
			System.out.print((cube*cube*cube)+ " ");
			cube--;
			n=n+2;
			
		}
	}
}