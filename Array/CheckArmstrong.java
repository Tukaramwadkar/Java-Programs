//Q23. Write a java program to find armstrong number of a array. 


public  class CheckArmstrong
{
	public static void main(String [] x)
	{
		
		
		int a[]={153, 123,380};
		
		int digits=0, temp=n;
		
		for(int t=temp; t>0; t=t/10)
		{
			digits++;
		}
		
		int sum=0;
		
		for(int i=temp; t>0;t=t/10)
		{
			int d=t%10;
			int power=1;
			
			for(int i=0; i<digits; i++)
			{
				power*=d;
			}
			
			sum+=power;
		}
		if(sum==n)
		{
			System.out.println(n);
		}
	}
}