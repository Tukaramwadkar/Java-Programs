/*
16. Generate Multiplication Table 
● Create a class MultiplicationTable with a method printTable to print 
the table of a given number. 
● Explanation: Explains nested loops and formatted printing.
*/

class MultiplicationTable
{
	void printTable(int n)
	{
		for(int i=1; i<=10; i++)
		{
			System.out.println(n+ "x" +i+ "=" +(n*i));
		}
	}
}
public class Q16
{
	public static void main(String [] x)
	{
		MultiplicationTable m1=new MultiplicationTable();
		m1.printTable(5);
	}
}