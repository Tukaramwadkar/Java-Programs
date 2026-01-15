//check prime number using flag
public class PrimeFlag
{
	public static void main(String [] x)
	{
		int num=7, i=2;
		boolean flag=false;
		
		while(i<=num/2)
		{
			if(num%i==0)
			{
				flag=true;
				break;
			}
			i++;
		}
		if (flag==false) System.out.println("Prime");
		else System.out.println("not prime");
	}
}