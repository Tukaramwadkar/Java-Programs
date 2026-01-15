public class SwapVar
{
	public static void main(String [] x)
	{
		int a= Integer.parseInt(x[0]);//a=10
		int b= Integer.parseInt(x[1]);//b=20
		a=a+b;   //10+20=30   a=30
		b=a-b;    //30-20=10   b=10
		a=a-b;     //30-10=20   a=20
		System.out.println("Swapping Variable are");
		System.out.println("A after swapping:" +a);
		System.out.println("B after swapping:" +b);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>java SwapVar 10 20
Swapping Variable are
A after swapping:20
B after swapping:10