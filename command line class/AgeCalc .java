public class AgeCalc 
{
    public static void main(String[] args) 
	{
        int birthYear = Integer.parseInt(args[0]);  
        int currentYear = 2025;                     
        int age = currentYear - birthYear;

        System.out.println("Your age is: " + age);
    }
}