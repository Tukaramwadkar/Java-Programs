//Display following series
//1 2 4 7 11 16 22 29 37 46


public class SAPP
{
	public static void main(String [] x)
	{
		int num=1;
		int i=1;
		
		while(i<=10)
		{
			System.out.print(num+ " ");
			num=num+i;
			i++;
		}
	}
}