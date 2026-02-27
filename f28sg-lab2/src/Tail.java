

public class Tail {

	/**
	 * factorial calculates the factorial of a number n using tail recursion.
	 *
	 * @param n the number to calculate the factorial of
	 * @return the factorial of n
	 */
	public static int factorial(int n) {
		return tailFactorial(n,1);
	}

	/**
	 * tailFactorial is a helper method that calculates the factorial of a number n
	 * using tail recursion.
	 *
	 * @param n the number to calculate the factorial of
	 * @param res the result of the factorial calculation
	 * @return the factorial of n
	 */
	private static int tailFactorial(int n,int res){
		if (n == 0)
			return res;
		else 
			return tailFactorial(n-1,n*res);
	}

	/**
	 * sum calculates the sum of the first n natural numbers using tail recursion.
	 *
	 * @param n the number of natural numbers to sum
	 * @return the sum of the first n natural numbers
	 */
	public static int sum(int n) {
		return tailSum(n,0);
	}
	
	/**
	 * tailSum is a helper method that calculates the sum of the first n natural numbers
	 * using tail recursion.
	 *
	 * @param n the number of natural numbers to sum
	 * @param sum the result of the sum calculation
	 * @return the sum of the first n natural numbers
	 */
	private static int tailSum(int n,int sum){
		if(n==0)
			return sum;
		else
			return tailSum(n-1,n+sum);
	}
		
	/**
	 * multiply calculates the product of two numbers m and n using tail recursion.
	 *
	 * @param m the first number
	 * @param n the second number
	 * @return the product of m and n
	 */
	public static int multiply(int m, int n) {
		return tailMultiply(m,n,0);
	}
	
	/**
	 * tailMultiply is a helper method that calculates the product of two numbers m and n
	 * using tail recursion.
	 *
	 * @param m the first number
	 * @param n the second number
	 * @param sum the result of the product calculation
	 * @return the product of m and n
	 */
	private static int tailMultiply(int m,int n,int sum){
		if(n==0)
			return sum;
		else
			return tailMultiply(m,n-1,sum+m);
	}

}
