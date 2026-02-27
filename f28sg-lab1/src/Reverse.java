
public class Reverse {

	// Part 2
	//
	// TODO Where N is the length of array 'arr' the complexity is:
	//
	// O(N)
	//
	// Because:
	// The method uses a stack to reverse the array.
	// The stack is filled with the elements of the array and
	// then the elements are popped from the stack and put back into the array.
	// This is done in a single loop twice, so the time complexity is O(N).

	/**
	 * Reverses the elements of the array.
	 *
	 * @param arr The array to reverse.
	 */
	public static void reverse(String[] arr) {
		Stack stack = new Stack(arr.length);
		for (String s : arr) {
			stack.push(s);
		}
		for (int i = 0; i < arr.length; i++) {
			arr[i] = stack.pop().toString();
		}
	}
	
}
