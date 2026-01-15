//check number is armstrong number

public class ArmstorngApp
{
	public static void main(String [] x)
	{
		int num=153, temp=num, sum=0;
		
		while(num!=0)
		{
			int digit=num%10;
			sum=sum+digit*digit*digit;
			num=num/10;
		}
		String result=(sum==temp)? "number is armstrong" 
							:"Number is not armstrong";
						
			System.out.println(result);
		
		
	}
}
