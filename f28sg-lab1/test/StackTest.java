import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;


public class StackTest {

	Stack st;
	@Before
	public void setup()
	{
		st = new Stack(2);
	}
	
	/*
	 * Part1: complete the following test methods as specified.
	 */
	
	@Test
	public void testPushEmptySize() {
		assertEquals(0, st.size());
	}
	
	@Test
	public void testPushNonEmptySize() {
		st.push("A");
		st.push("B");
		assertEquals(2, st.size());
	}
	
	@Test
	public void testPopTwo() {
		st.push("A");
		st.push("B");
		assertEquals("B", st.pop());
		assertEquals("A", st.pop());
	}
	
	@Test
	public void testTopTwo() {
		st.push("A");
		assertEquals("A", st.top());

		st.push("B");
		assertEquals("B", st.top());
	}
	
	
	@Test(expected = StackException.class)
	public void testEmptyPop() throws Exception {
		st.pop();
		throw new Exception("stack is empty");
	}

	@Test(expected = StackException.class)
	public void testFullPush() throws Exception {
		st.push("A");
		st.push("B");
		st.push("C");
		throw new Exception("stack is full");
	}

}
