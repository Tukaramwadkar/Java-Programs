/* Q5. Write a Java program to display the following series using function :  
 3   6   12   24   48   96  192  
 (Each term doubles from the previous term starting at 3)
*/

public class Q5
{
	public static void main(String [] x)
	{
		int num=3;
		int res=series(num);
		System.out.println("Display series" +res);
	}
	public static int series(int num)
	{
		int temp=1;
		while(num!=0)
		{
			temp=temp*num;
		}
		return temp;
	}
}