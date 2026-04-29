//Name: Basel Najjar || ID: 1220073

package application;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ReportGenerator {

	// generate report for Custom mode: original + postfix + prefix + errors
	// Time: O(n)
	public static void generateCustomReport(File outFile, ArrayList<String> expressions, LanguageDomain domain,
			PrecedenceRules rules) {

		if (outFile == null)
			throw new IllegalStateException("Output file is null");
		if (expressions == null)
			throw new IllegalStateException("Expressions list is null");

		try (PrintWriter pw = new PrintWriter(outFile)) {

			pw.println("---> Custom Notation Report <---");
			pw.println();

			for (int i = 0; i < expressions.size(); i++) {
				String expr = expressions.get(i);

				pw.println("Expression #" + (i + 1));
				pw.println("Original: " + expr);

				String err = Validator.validateCustom(expr, domain, rules);
				if (err != null) {
					pw.println("Error: " + err);
					pw.println("--------------------------------");
					continue;
				}
				try {
					String postfix = NotationEngine.infixToPostfixCustom(expr, domain, rules);
					String prefix = NotationEngine.infixToPrefixCustom(expr, domain, rules);

					pw.println("Postfix: " + postfix);
					pw.println("Prefix : " + prefix);
					pw.println("Error  : NONE");
				} catch (Exception ex) {
					pw.println("Error  : " + ex.getMessage());
				}
				pw.println("--------------------------------");
			}

		} catch (Exception e) {
			throw new IllegalStateException("Failed to write report: " + e.getMessage());
		}
	}

	// generate report for Conventional mode: original + postfix + prefix +
	// evaluation + errors
	// Time: O(k * (conversion + evaluation))
	public static void generateConventionalReport(File outFile, ArrayList<String> expressions) {

		if (outFile == null)
			throw new IllegalStateException("Output file is null");
		if (expressions == null)
			throw new IllegalStateException("Expressions list is null");

		try (PrintWriter pw = new PrintWriter(outFile)) {

			pw.println("---> Conventional Notation Report <---");
			pw.println();

			for (int i = 0; i < expressions.size(); i++) {
				String expr = expressions.get(i);

				pw.println("Expression #" + (i + 1));
				pw.println("Original: " + expr);

				String err = Validator.validateConventional(expr);
				if (err != null) {
					pw.println("Error: " + err);
					pw.println("--------------------------------");
					continue;
				}

				try {
					String postfix = NotationEngine.infixToPostfixConventional(expr);
					String prefix = NotationEngine.infixToPrefixConventional(expr);

					pw.println("Postfix: " + postfix);
					pw.println("Prefix : " + prefix);

					int value = NotationEngine.evaluatePostfixConventional(postfix);
					pw.println("Value  : " + value);

					pw.println("Error  : NONE");
				} catch (Exception ex) {
					pw.println("Error  : " + ex.getMessage());
				}
				pw.println("--------------------------------");

			}

		} catch (Exception e) {
			throw new IllegalStateException("Failed to write report: " + e.getMessage());
		}
	}
}
