//check character is alphabets or not

public class Checkcharacter
{
	public static void main(String [] x)
	{
		char ch='n';
		
		if ((ch >='A' && ch<='Z')  || (ch>='a'  && ch<='z'))
		{
			System.out.println(ch+ " is alphabets");
		}
		else
		{
			System.out.println(ch+ "is  not alphabets");
		}
	}
}