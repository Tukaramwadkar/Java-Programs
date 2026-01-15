//check number is strong number or not

public class StrongNumber
{
	public static void main(String [] x)
	{
		int n=145;
		int num=1,sum=0;
		
		while(num<=n) // 1<=145
		{
			int temp=n;   // tem=145
			sum=0;
			
			while(temp>0) // 14
			{
				int digit=temp%10;  // rem =5
			
				int fact=1;
				int i=1;
				while(i<=digit)  // 5<=5
				{
					fact=fact*i;  // 1*5= 5*2=10*3=30*4=120
					
					i++;
				}
				sum=sum+fact;  // sum=120
				temp=temp/10;// 14
			}
			
			num++;
		}
		
		if(sum==n)
			{
				System.out.println(sum);
			}
	}
}
