//Name: Basel Najjar || ID: 1220073

package application;

//store and manages operator precedence rules for custom mode
public class PrecedenceRules {

	private CircularDoublyLinkedList<Rule> rules;

	public PrecedenceRules() {
		rules = new CircularDoublyLinkedList<>();
	}

	public void clear() {
		rules.clear();
	}

	// add operator with precedence
	// Time: O(n)
	public void addRule(String op, int prec, boolean leftAssoc) {
		if (op == null)
			return;
		op = op.trim();
		if (op.isEmpty())
			return;

		if (!containsOperator(op)) {
			rules.insertFirst(new Rule(op, prec, leftAssoc));
		}
	}

	// Time: O(n)
	public boolean containsOperator(String op) {
		return findRule(op) != null;
	}

	public int prec(String op) {
		Rule r = findRule(op);

		if (r == null) {
			return 0;
		} else {
			return r.prec;
		}
	}

	// Time: O(n)
	public boolean isLeftAssoc(String op) {
		Rule r = findRule(op);

		if (r == null) {
			return true;
		} else {
			return r.leftAssoc;
		}
	}

	// Time: O(n)
	private Rule findRule(String op) {
		if (op == null)
			return null;
		op = op.trim();
		if (op.isEmpty())
			return null;

		DNode<Rule> curr = rules.getHead().getNext();
		while (curr != rules.getHead()) {
			if (curr.getData().op.equals(op))
				return curr.getData();
			curr = curr.getNext();
		}
		return null;
	}

	// small inner class
	public static class Rule {
		String op;
		int prec;
		boolean leftAssoc;

		public Rule(String op, int prec, boolean leftAssoc) {
			this.op = op;
			this.prec = prec;
			this.leftAssoc = leftAssoc;
		}

		@Override
		public String toString() {
			return op + ":" + prec;
		}
	}
}
