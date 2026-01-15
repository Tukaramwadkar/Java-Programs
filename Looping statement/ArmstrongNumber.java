//print armstrong number
import java.util.*;
public class ArmstrongNumber{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int no, count=0,temp,sum=0;
		System.out.println("Enter number from keyboard");
		no=sc.nextInt();
		temp=no;
		while(no!=0);
		{
			++count;
			no=no/10;
		}
		no=temp;
			while(no!=0)
			{
				int rem=no%10;
				no=no/10;
				int p=1,j=1;
					while(j<=count)
					{
						p=p*rem;
				
						j++;
					}
					sum=sum+p;
		}
		String msg=temp==sum?"Armstrong": "Not Armstrong";
		System.out.println(msg);
	}
}
		