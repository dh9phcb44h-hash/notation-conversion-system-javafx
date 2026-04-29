//Name: Basel Najjar || ID: 1220073

package application;

public class ConventionalRules {

	// is this token operater or what
	// isOperator("+") → true
	// isOperator("5") → false
	// Time: O(1)
	public static boolean isOperator(String t) {
		return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("^");
	}

	// for the priority
	// Time: O(1)
	public static int prec(String op) {
		if (op.equals("+") || op.equals("-"))
			return 1;
		if (op.equals("*") || op.equals("/"))
			return 2;
		if (op.equals("^"))
			return 3;
		return 0;
	}

	// when we have the same priority who will work first
	// Time: O(1)
	public static boolean isLeftAssoc(String op) {
		if (op.equals("^"))
			return false;
		return true;
	}
}
