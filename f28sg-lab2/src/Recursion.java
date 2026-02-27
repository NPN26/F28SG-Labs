public class Recursion {

	// Part 1: complete
	/**
	 * This method returns the sum of the first n natural numbers
	 * @param n the number of natural numbers to sum
	 * @return the sum of the first n natural numbers
	 */
	public static int sum(int n){
		if (n == 1) {
			return 1;
		}
		return n + sum(n-1);
	}

	// Part 1 complete
	/**
	 * This method returns the product of two numbers
	 * @param m number 1
	 * @param n number 2
	 * @return the product of m and n
	 */
	public static int multiply(int m, int n){
		if (n == 0) {
			return 0;
		}
		if (n>0) {
			return m + multiply(m, n - 1);
		}
		return -m + multiply(m, n + 1);
	}
	
	// Part 1: complete
	/**
	 * This method returns the nth Fibonacci number
	 * @param n the index of the Fibonacci number
	 * @return the nth Fibonacci number
	 */
	public static int Fibonacci(int n){
		if (n == 0) {
			return 0;
		}
		if (n == 1) {
			return 1;
		}
		return Fibonacci(n-1) + Fibonacci(n-2);
	}


}