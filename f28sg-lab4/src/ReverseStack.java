public class ReverseStack {


	/*
	 * 1: complete implementation
	 */
	/** Reverses the order of elements in the given stack
	 *
	 * O(N)
	 * 
	 * Because: we have to iterate through all the elements in the stack twice in 2 separate loops
	 * 
	 * @param st the stack to be reversed
	 */
	public static <T> void reverseStack(Stack<T> st){
		Queue<T> q = new Queue<T>(st.size()+1);
		if (st.isEmpty()) {
			return;
		}
		while (!st.isEmpty()) {
			q.enqueue(st.pop());
		}
		while (!q.isEmpty()) {
			st.push(q.dequeue());
		}
	}
	
	
	
	
}
