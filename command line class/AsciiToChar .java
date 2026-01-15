import java.util.Scanner;

public class AsciiToChar 
{
    public static void main(String[] x)
	{
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an ASCII value:");
        int ascii = scanner.nextInt();

        char character = (char) ascii; 
        System.out.println("Character for ASCII value " + ascii + " is: " + character);
    }
}