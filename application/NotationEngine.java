//Name: Basel Najjar || ID: 1220073
package application;

import java.util.List;

//the engine of conversion 
public class NotationEngine {

	// ------------------> Conventional: infix to postfix <------------------

	// static to call it without doing an object for ex:
	// NotationEngine.infixToPostfixConventional("5 + 3");
	// Time:O(n) it might go up cause of StackUsingQueue push
	public static String infixToPostfixConventional(String expr) {

		// convert the line to tokens:
		// "5 + 3 * 2" ----> ["5", "+", "3", "*", "2"]
		List<String> tokens = Tokenizer.tokenizeBySpace(expr);
		// create a stack we added 5 for the extra ()
		// String stack because we store operators and tokens as they are
		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);
		// store the result
		String result = "";

		// go through all tokens
		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i);

			// if the token is number go to the result without stack
			if (isNumber(t)) {
				result += t + " ";
			}
			// left bracket ( we put it in the stack
			else if (t.equals("(")) {
				st.push(t);
			}
			// right bracket )
			else if (t.equals(")")) {
				// we remove the stack for the left bracket (
				while (!st.isEmpty() && !st.peek().equals("(")) {
					result += st.pop() + " ";
				}
				// if we didnt find ) wrong expression
				if (st.isEmpty())
					throw new IllegalStateException("Mismatched parentheses");
				// remove
				st.pop();
			}
			// if the token is operator ex: ^ / * - +
			else if (ConventionalRules.isOperator(t)) {
				// To compare the priority between a new operator (t) and the one above the
				// stack (top)
				while (!st.isEmpty() && ConventionalRules.isOperator(st.peek())) {
					String top = st.peek();
					// If the one above is higher it must come out first
					boolean higher = ConventionalRules.prec(top) > ConventionalRules.prec(t);
					// for ex: 1-3-5 the same priority we start left
					boolean equalAndLeft = ConventionalRules.prec(top) == ConventionalRules.prec(t)
							&& ConventionalRules.isLeftAssoc(t);
					// If the condition is true: retrieve the top value and add it to the result
					if (higher || equalAndLeft) {
						result += st.pop() + " ";
					} else {
						break;
					}
				}
				// put the new operator
				st.push(t);
				// else if the token isnt a num operator and bracket
			} else {
				throw new IllegalStateException("Invalid token: " + t);
			}
		}

		// after we finished the stack we might have some left operators in the stack
		// we must get them out
		while (!st.isEmpty()) {
			String x = st.pop();
			// if we have a bracket wrong
			if (x.equals("("))
				throw new IllegalStateException("Mismatched parentheses");
			result += x + " ";
		}
		// return the result trim to remove spaces
		return result.trim();
	}

	// helper method
	// Time: O(n)
	private static boolean isNumber(String s) {
		// empty or null
		if (s == null || s.isEmpty())
			return false;
		// check every character
		for (int i = 0; i < s.length(); i++) {
			if (!Character.isDigit(s.charAt(i)))
				return false;
		}
		return true;
	}

	// -------------------> Conventional: postfix evaluation<-------------------

	// postfix evaluation
	// example: "5 3 2 * +" --> 11
	// Time: O(n) tokens
	public static int evaluatePostfixConventional(String postfix) {

		// tokens:
		// "5 3 2 * +" --> ["5","3","2","*","+"]
		List<String> tokens = Tokenizer.tokenizeBySpace(postfix);

		// stack of integers
		// Integer stack because we store values ​​and calculate
		StackUsingQueue<Integer> st = new StackUsingQueue<>(tokens.size() + 5);

		// go through all tokens
		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i);

			// if number --> push it
			if (isNumber(t)) {
				int val = Integer.parseInt(t);
				st.push(val);
			}
			// if operator --> pop two numbers and apply
			else if (ConventionalRules.isOperator(t)) {

				// at least two numbers
				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				int b = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				int a = st.pop();

				int res = applyOperator(a, b, t);
				st.push(res);

			} else {
				throw new IllegalStateException("Invalid token: " + t);
			}
		}

		// after finish there must be exactly one result
		if (st.isEmpty())
			throw new IllegalStateException("Empty postfix expression");

		int ans = st.pop();
		// extra items wrong
		if (!st.isEmpty())
			throw new IllegalStateException("Invalid postfix (extra operands)");

		return ans;
	}

	// helper to compute a op b
	// Time: O(1)
	private static int applyOperator(int a, int b, String op) {

		if (op.equals("+"))
			return a + b;
		if (op.equals("-"))
			return a - b;
		if (op.equals("*"))
			return a * b;

		if (op.equals("/")) {
			if (b == 0)
				throw new IllegalStateException("Division by zero");
			return a / b;
		}

		if (op.equals("^")) {
			// power with integers
			if (b < 0)
				throw new IllegalStateException("Negative exponent not supported");
			int res = 1;
			for (int i = 0; i < b; i++)
				res *= a;
			return res;
		}

		throw new IllegalStateException("Unknown operator: " + op);
	}

	// -------------------> Conventional: infix to prefix <-----------------

	// reverse tokens swap ( and ) get postfix using infixToPostfixConventional
	// reverse postfix tokens --> prefix
	public static String infixToPrefixConventional(String expr) {

		// tokenize infix
		List<String> tokens = Tokenizer.tokenizeBySpace(expr);

		// reverse tokens + swap parentheses
		String reversedInfix = buildReversedInfixWithSwappedParens(tokens);

		// convert to postfix (using your existing method)
		String postfix = infixToPostfixConventional(reversedInfix);

		// reverse postfix tokens --> prefix
		return reverseTokens(postfix);
	}

	// helper: reverse infix tokens and swap parentheses
	// Time: O(n)
	private static String buildReversedInfixWithSwappedParens(List<String> tokens) {
		String res = "";

		for (int i = tokens.size() - 1; i >= 0; i--) {
			String t = tokens.get(i);

			if (t.equals("("))
				t = ")";
			else if (t.equals(")"))
				t = "(";

			res += t + " ";
		}

		return res.trim();
	}

	// helper: reverse tokens in a space separated string
	// Time: O(n)
	private static String reverseTokens(String s) {
		List<String> tokens = Tokenizer.tokenizeBySpace(s);
		String res = "";

		for (int i = tokens.size() - 1; i >= 0; i--) {
			res += tokens.get(i) + " ";
		}

		return res.trim();
	}

	// ----------------> Conventional: postfix to prefix <---------------

	// convert postfix expression to prefix
	// example: "5 3 2 * +" --> "+ 5 * 3 2"
	// Time: O(n)
	public static String postfixToPrefixConventional(String postfix) {

		// split postfix into tokens
		// "5 3 2 * +" --> ["5", "3", "2", "*", "+"]
		List<String> tokens = Tokenizer.tokenizeBySpace(postfix);
		// stack to build prefix expressions
		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		// go through tokens from left to right
		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i);
			// if token is a number push it
			if (isNumber(t)) {
				st.push(t);
			}
			// if token is operator
			else if (ConventionalRules.isOperator(t)) {
				// postfix needs two operands before operator
				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix");
				String b = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix");
				String a = st.pop();
				// build prefix expression: op a b
				// example: "*" + "3" + "2" --> "* 3 2"
				String expr = t + " " + a + " " + b;
				// push the new expression back
				st.push(expr);

			} else {
				throw new IllegalStateException("Invalid token: " + t);
			}
		}
		// after processing there must be exactly one expression
		if (st.isEmpty())
			throw new IllegalStateException("Invalid postfix");
		String ans = st.pop();
		// if something still exists --> wrong expression
		if (!st.isEmpty())
			throw new IllegalStateException("Invalid postfix");
		return ans;
	}

	// -----------------> Conventional: prefix to postfix <----------------

	// convert prefix expression to postfix
	// example: "+ 5 * 3 2" --> "5 3 2 * +"
	// Time: O(n)
	public static String prefixToPostfixConventional(String prefix) {

		// split prefix into tokens
		// "+ 5 * 3 2" --> ["+", "5", "*", "3", "2"]
		List<String> tokens = Tokenizer.tokenizeBySpace(prefix);
		// stack to build postfix expressions
		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);
		// traverse from right to left
		for (int i = tokens.size() - 1; i >= 0; i--) {
			String t = tokens.get(i);
			// if token is number push it
			if (isNumber(t)) {
				st.push(t);
			}
			// if token is operator
			else if (ConventionalRules.isOperator(t)) {
				// prefix operator must have two operands
				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix");
				String a = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix");
				String b = st.pop();
				// build postfix expression: a b op
				// example: "3 2 *"
				String expr = a + " " + b + " " + t;
				// push the new expression back
				st.push(expr);

			} else {
				throw new IllegalStateException("Invalid token: " + t);
			}
		}
		// exactly one result
		if (st.isEmpty())
			throw new IllegalStateException("Invalid prefix");
		String ans = st.pop();

		if (!st.isEmpty())
			throw new IllegalStateException("Invalid prefix");
		return ans;
	}

	// -----------------> Conventional: postfix to infix <------------------

	// example: "5 3 2 * +" --> "( 5 + ( 3 * 2 ) )"
	// Time: O(n)
	public static String postfixToInfixConventional(String postfix) {

		List<String> tokens = Tokenizer.tokenizeBySpace(postfix);

		// stack holds partial infix expressions
		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i).trim();
			if (t.isEmpty())
				continue;

			// number
			if (isNumber(t)) {
				st.push(t);
			}
			// operator
			else if (ConventionalRules.isOperator(t)) {

				// need two operands
				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				String b = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				String a = st.pop();

				// build infix with parentheses to keep correctness
				String expr = "( " + a + " " + t + " " + b + " )";
				st.push(expr);

			} else {
				throw new IllegalStateException("Invalid token: " + t);
			}
		}

		if (st.isEmpty())
			throw new IllegalStateException("Invalid postfix (empty result)");
		String ans = st.pop();

		if (!st.isEmpty())
			throw new IllegalStateException("Invalid postfix (extra operands)");

		return ans;
	}

	// -----------------> Conventional: prefix to infix <-----------------

	// example: "+ 5 * 3 2" --> "( 5 + ( 3 * 2 ) )"
	// Time: O(n)
	public static String prefixToInfixConventional(String prefix) {

		List<String> tokens = Tokenizer.tokenizeBySpace(prefix);

		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		// traverse from right to left
		for (int i = tokens.size() - 1; i >= 0; i--) {
			String t = tokens.get(i).trim();
			if (t.isEmpty())
				continue;

			if (isNumber(t)) {
				st.push(t);
			} else if (ConventionalRules.isOperator(t)) {

				// need two operands
				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix (missing operands)");
				String a = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix (missing operands)");
				String b = st.pop();

				String expr = "( " + a + " " + t + " " + b + " )";
				st.push(expr);

			} else {
				throw new IllegalStateException("Invalid token: " + t);
			}
		}

		if (st.isEmpty())
			throw new IllegalStateException("Invalid prefix (empty result)");
		String ans = st.pop();

		if (!st.isEmpty())
			throw new IllegalStateException("Invalid prefix (extra operands)");

		return ans;
	}

	// ------------------------> Custom: infix to postfix <-----------------------

	// example: "A + B * C" --> "A B C * +"
	// Time: O(n)
	public static String infixToPostfixCustom(String expr, LanguageDomain domain, PrecedenceRules rules) {

		// check inputs
		if (domain == null)
			throw new IllegalStateException("LanguageDomain is null");
		if (rules == null)
			throw new IllegalStateException("PrecedenceRules is null");

		// tokenize by spaces
		List<String> tokens = Tokenizer.tokenizeBySpace(expr);

		// stack for operators
		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		// result string
		String result = "";

		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i).trim();

			// skip empty tokens
			if (t.isEmpty())
				continue;

			// operand
			if (domain.contains(t)) {
				result += t + " ";
			}

			// left
			else if (t.equals("(")) {
				st.push(t);
			}

			// right
			else if (t.equals(")")) {

				// pop until "("
				while (!st.isEmpty() && !st.peek().equals("(")) {
					result += st.pop() + " ";
				}

				// if no "(" found --> mismatch
				if (st.isEmpty())
					throw new IllegalStateException("Mismatched parentheses");

				// remove "("
				st.pop();
			}

			// operator
			else if (rules.containsOperator(t)) {

				// while top of stack is an operator compare
				while (!st.isEmpty() && rules.containsOperator(st.peek())) {

					String top = st.peek();

					// higher on stack should go out first
					boolean higher = rules.prec(top) > rules.prec(t);

					// same + left associative --> pop top first
					boolean equalAndLeft = rules.prec(top) == rules.prec(t) && rules.isLeftAssoc(t);

					if (higher || equalAndLeft) {
						result += st.pop() + " ";
					} else {
						break;
					}
				}

				// push the new operator
				st.push(t);
			}

			// invalid token
			else {
				throw new IllegalStateException("Invalid token (not operand/operator): " + t);
			}
		}

		// pop remaining operators
		while (!st.isEmpty()) {
			String x = st.pop();

			// leftover "(" means mismatch
			if (x.equals("("))
				throw new IllegalStateException("Mismatched parentheses");

			result += x + " ";
		}

		return result.trim();
	}

	// ------------------------> Custom: infix to prefix <----------------------

	// reverse tokens + swap parentheses --> get postfix --> reverse postfix tokens
	// Time: O(n)
	public static String infixToPrefixCustom(String expr, LanguageDomain domain, PrecedenceRules rules) {

		// tokenize infix
		List<String> tokens = Tokenizer.tokenizeBySpace(expr);

		// reverse tokens + swap parentheses
		String reversedInfix = buildReversedInfixWithSwappedParens(tokens);

		// convert to postfix using custom rules
		String postfix = infixToPostfixCustom(reversedInfix, domain, rules);

		// reverse postfix tokens -> prefix
		return reverseTokens(postfix);
	}

	// ------------------------> Custom: postfix to prefix <----------------------

	// convert postfix expression Custom Mode to prefix
	// example: "A B C * +" --> "+ A * B C"
	// Time: O(n)
	public static String postfixToPrefixCustom(String postfix, LanguageDomain domain, PrecedenceRules rules) {

		// check inputs
		if (domain == null)
			throw new IllegalStateException("LanguageDomain is null");
		if (rules == null)
			throw new IllegalStateException("PrecedenceRules is null");

		// split postfix into tokens
		// "A B C * +" --> ["A","B","C","*","+"]
		List<String> tokens = Tokenizer.tokenizeBySpace(postfix);

		// stack to build prefix expressions
		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		// go through tokens left to right
		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i).trim();

			// skip empty
			if (t.isEmpty())
				continue;

			// operand: must exist in language domain
			if (domain.contains(t)) {
				st.push(t);
			}

			// operator: must exist in precedence rules
			else if (rules.containsOperator(t)) {

				// postfix needs two operands before the operator
				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				String b = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				String a = st.pop();

				// build prefix: op a b
				// "*" + "B" + "C" --> "* B C"
				String expr = t + " " + a + " " + b;

				// push the combined expression back
				st.push(expr);
			}

			// invalid token not operand and not operator
			else {
				throw new IllegalStateException("Invalid token (not in domain/rules): " + t);
			}
		}

		// after finishing there must be exactly one expression
		if (st.isEmpty())
			throw new IllegalStateException("Invalid postfix (empty result)");

		String ans = st.pop();

		// if stack still has items --> extra operands --> wrong postfix
		if (!st.isEmpty())
			throw new IllegalStateException("Invalid postfix (extra operands)");

		return ans;
	}

	// -----------------------> Custom: prefix to postfix <-----------------------

	// convert prefix expression Custom Mode to postfix
	// example: "+ A * B C" --> "A B C * +"
	// Time: O(n)
	public static String prefixToPostfixCustom(String prefix, LanguageDomain domain, PrecedenceRules rules) {

		// check inputs
		if (domain == null)
			throw new IllegalStateException("LanguageDomain is null");
		if (rules == null)
			throw new IllegalStateException("PrecedenceRules is null");

		// split prefix into tokens
		// "+ A * B C" --> ["+","A","*","B","C"]
		List<String> tokens = Tokenizer.tokenizeBySpace(prefix);

		// stack to build postfix expressions
		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		// traverse from right to left this is the trick for prefix
		for (int i = tokens.size() - 1; i >= 0; i--) {
			String t = tokens.get(i).trim();

			// skip empty
			if (t.isEmpty())
				continue;

			// operand: must exist in language domain
			if (domain.contains(t)) {
				st.push(t);
			}

			// operator: must exist in precedence rules
			else if (rules.containsOperator(t)) {

				// prefix operator must have two operands after it
				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix (missing operands)");
				String a = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix (missing operands)");
				String b = st.pop();

				// build postfix: a b op
				// "B" "C" "*" --> "B C *"
				String expr = a + " " + b + " " + t;

				// push the combined expression back
				st.push(expr);
			}

			// invalid token not operand and not operator
			else {
				throw new IllegalStateException("Invalid token (not in domain/rules): " + t);
			}
		}

		// after finishing there must be exactly one expression
		if (st.isEmpty())
			throw new IllegalStateException("Invalid prefix (empty result)");

		String ans = st.pop();

		// if stack still has items --> extra operands --> wrong prefix
		if (!st.isEmpty())
			throw new IllegalStateException("Invalid prefix (extra operands)");

		return ans;
	}
	// ------------------------> Custom: postfix to infix <-----------------------

	// example: "A B C * +" --> "( A + ( B * C ) )"
	// Time: O(n)
	public static String postfixToInfixCustom(String postfix, LanguageDomain domain, PrecedenceRules rules) {

		if (domain == null)
			throw new IllegalStateException("LanguageDomain is null");
		if (rules == null)
			throw new IllegalStateException("PrecedenceRules is null");

		List<String> tokens = Tokenizer.tokenizeBySpace(postfix);

		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i).trim();
			if (t.isEmpty())
				continue;

			// operand must exist in domain
			if (domain.contains(t)) {
				st.push(t);
			}
			// operator must exist in rules
			else if (rules.containsOperator(t)) {

				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				String b = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid postfix (missing operands)");
				String a = st.pop();

				String expr = "( " + a + " " + t + " " + b + " )";
				st.push(expr);

			} else {
				throw new IllegalStateException("Invalid token (not in domain/rules): " + t);
			}
		}

		if (st.isEmpty())
			throw new IllegalStateException("Invalid postfix (empty result)");
		String ans = st.pop();

		if (!st.isEmpty())
			throw new IllegalStateException("Invalid postfix (extra operands)");

		return ans;
	}

	// ------------------------> Custom: prefix to infix <-----------------------

	// example: "+ A * B C" --> "( A + ( B * C ) )"
	// Time: O(n)
	public static String prefixToInfixCustom(String prefix, LanguageDomain domain, PrecedenceRules rules) {

		if (domain == null)
			throw new IllegalStateException("LanguageDomain is null");
		if (rules == null)
			throw new IllegalStateException("PrecedenceRules is null");

		List<String> tokens = Tokenizer.tokenizeBySpace(prefix);

		StackUsingQueue<String> st = new StackUsingQueue<>(tokens.size() + 5);

		// traverse right to left
		for (int i = tokens.size() - 1; i >= 0; i--) {
			String t = tokens.get(i).trim();
			if (t.isEmpty())
				continue;

			if (domain.contains(t)) {
				st.push(t);
			} else if (rules.containsOperator(t)) {

				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix (missing operands)");
				String a = st.pop();

				if (st.isEmpty())
					throw new IllegalStateException("Invalid prefix (missing operands)");
				String b = st.pop();

				String expr = "( " + a + " " + t + " " + b + " )";
				st.push(expr);

			} else {
				throw new IllegalStateException("Invalid token (not in domain/rules): " + t);
			}
		}

		if (st.isEmpty())
			throw new IllegalStateException("Invalid prefix (empty result)");
		String ans = st.pop();

		if (!st.isEmpty())
			throw new IllegalStateException("Invalid prefix (extra operands)");

		return ans;
	}

}
