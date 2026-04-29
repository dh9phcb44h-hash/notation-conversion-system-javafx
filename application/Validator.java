package application;

import java.util.List;

public class Validator {

	// --------------------> Conventional validation <--------------------

	// validate conventional expression tokens numbers/operators/parentheses
	// return null if OK else return error message
	// Time: O(n)
	public static String validateConventional(String expr) {

		if (expr == null || expr.trim().isEmpty())
			return "Empty expression";

		List<String> tokens = Tokenizer.tokenizeBySpace(expr);

		// basic checks
		int balance = 0; // parentheses balance
		boolean expectOperand = true; // at start we expect number or '('

		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i).trim();
			if (t.isEmpty())
				continue;

			// "("
			if (t.equals("(")) {
				if (!expectOperand)
					return "Invalid order: '(' after operand/operator issue";
				balance++;
				continue;
			}

			// ")"
			if (t.equals(")")) {
				if (expectOperand)
					return "Invalid order: ')' while expecting operand";
				balance--;
				if (balance < 0)
					return "Mismatched parentheses";
				continue;
			}

			// number
			if (isNumber(t)) {
				if (!expectOperand)
					return "Invalid order: two operands in a row";
				expectOperand = false; // next should be operator or ')'
				continue;
			}

			// operator
			if (ConventionalRules.isOperator(t)) {
				if (expectOperand)
					return "Invalid order: operator while expecting operand";
				expectOperand = true; // next should be operand or '('
				continue;
			}

			return "Invalid token: " + t;
		}

		if (balance != 0)
			return "Mismatched parentheses";

		if (expectOperand)
			return "Expression ends with an operator";

		return null; // OK
	}

	// --------------------> Custom validation <--------------------

	// validate custom expression tokens
	// return null if OK else return error message
	// Time: O(n)
	public static String validateCustom(String expr, LanguageDomain domain, PrecedenceRules rules) {

		if (expr == null || expr.trim().isEmpty())
			return "Empty expression";
		if (domain == null)
			return "LanguageDomain is null";
		if (rules == null)
			return "PrecedenceRules is null";

		List<String> tokens = Tokenizer.tokenizeBySpace(expr);

		int balance = 0;
		boolean expectOperand = true;

		for (int i = 0; i < tokens.size(); i++) {
			String t = tokens.get(i).trim();
			if (t.isEmpty())
				continue;

			if (t.equals("(")) {
				if (!expectOperand)
					return "Invalid order: '('";
				balance++;
				continue;
			}

			if (t.equals(")")) {
				if (expectOperand)
					return "Invalid order: ')'";
				balance--;
				if (balance < 0)
					return "Mismatched parentheses";
				continue;
			}

			// operand must be in domain
			if (domain.contains(t)) {
				if (!expectOperand)
					return "Invalid order: two operands in a row";
				expectOperand = false;
				continue;
			}

			// operator must be in rules
			if (rules.containsOperator(t)) {
				if (expectOperand)
					return "Invalid order: operator while expecting operand";
				expectOperand = true;
				continue;
			}

			return "Invalid token (not in domain/rules): " + t;
		}

		if (balance != 0)
			return "Mismatched parentheses";

		if (expectOperand)
			return "Expression ends with an operator";

		return null; // OK
	}

	// helper: only positive integers
	// Time: O(n)
	private static boolean isNumber(String s) {
		if (s == null || s.isEmpty())
			return false;
		for (int i = 0; i < s.length(); i++) {
			if (!Character.isDigit(s.charAt(i)))
				return false;
		}
		return true;
	}
}
