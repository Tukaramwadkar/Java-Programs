//Display following series
// 1 4 9 16 25 36 49 64 81 100

public class SeriesShow
{
	public static void main(String [] x)
	{
		int i=1;
		int j=2;
		while(i<=9 && j<=10)
		{
			System.out.print((i*i)+ " ");
			System.out.print((j*j)+ " ");
			
			i=i+2;
			j=j+2;
		}
	}
}