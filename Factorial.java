import java.math.BigInteger;
import java.util.Scanner;
public class Factorial 
{
	public static BigInteger factorial(int n)
	{
		if(n<0) throw new IllegalArgumentException("Negative number not allowed!");
		if(n==0 || n==1) return BigInteger.ONE;
		return BigInteger.valueOf(n).multiply(factorial(n-1)); 
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a non-negative integer: ");
		if(!sc.hasNextInt())
		{
			System.out.println("Invalid input. please enter an integer.");
			sc.close();
			return;
		}
		
		int n = sc.nextInt();
		sc.close();
		
		if(n<0)
		{
			System.out.println("Factorial not defined for negative numbers.");
			return;
		}
		System.out.println(n + " != " + factorial(n).toString());
		
	}

}

