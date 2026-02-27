// exception used for Q5
class CalculateException extends RuntimeException{    
	public CalculateException(String err) {
		super(err);
	}
}

public class Calculator {

	/*
	 *  Methods for Part 3
	 */

	/**
	 * Calculate the result of the expression given in Polish notation
	 *
	 * @param cmds the expression in Polish notation
	 * @return the result of the expression
	 */
	public static int calculate(String [] cmds){
		Stack pstack = new Stack(cmds.length);

		for (int i = cmds.length-1; i >= 0; i--) {
			if (isNumber(cmds[i])) {
				pstack.push(cmds[i]);
			} else {
				String fst = pstack.pop().toString();
				String snd = pstack.pop().toString();
				pstack.push(applyOp(fst,cmds[i],snd));
			}
		}

		return convert(pstack.top().toString());
	}	

	/**
	 * Convert a string to an integer
	 *
	 * @param s the string to convert
	 * @return the integer value of the string
	 * @throws NumberFormatException if the string is not a number
	 */
	public static int convert(String s) throws NumberFormatException{
		try {
			return Integer.parseInt(s);
		} catch (NumberFormatException e) {
			throw new NumberFormatException("Not a number");
		}
	}

	/**
	 * Check if a string is a number
	 *
	 * @param s the string to check
	 * @return true if the string is a number, false otherwise
	 */
	public static boolean isNumber(String s){
		try {
			convert(s);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	/**
	 * Apply an operator to two numbers
	 *
	 * @param fst the first number
	 * @param op the operator
	 * @param snd the second number
	 * @return the result of the operation
	 */
	public static int applyOp(String fst,String op,String snd){
		switch (op) {
			case "+":
				return convert(fst) + convert(snd);
			case "-":
				return convert(fst) - convert(snd);
			case "*":
				return convert(fst) * convert(snd);
			case "/":
				return convert(fst) / convert(snd);
			default:
				return 0;
		}
	}

	// main operation to calculate using Polish notation directly

	/**
	 * Calculate the result of the expression given in Polish notation
	 *
	 * @param cmds	the expression in Polish notation
	 * @return the result of the expression
	 */
    public static int calculatePolish(String [] cmds){
		Stack pstack = new Stack(cmds.length);

		for(String ele: cmds){
			String temp = ele;
			while(isNumber(temp) && isNumber(pstack.top().toString())){
				String fst = pstack.pop().toString();
				String snd = temp;
				String opr = pstack.pop().toString();
				temp = String.valueOf(applyOp(fst, opr, snd));
				if(pstack.isEmpty()){
					pstack.push(temp);
					break;
				}
			}
			pstack.push(temp);
		}
    	return convert(pstack.top().toString()); // dummy value
    }
}
