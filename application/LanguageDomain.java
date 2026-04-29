//Name: Basel Najjar || ID: 1220073
package application;

// this class stores the valid operands for Custom Notation Mode
// example: A B C D E
public class LanguageDomain {

	private CircularDoublyLinkedList<String> operands;

	// constructor
	// Time: O(1)
	public LanguageDomain() {
		// create an empty list
		operands = new CircularDoublyLinkedList<>();
	}

	// clear all operands
	// Time: O(1)
	public void clear() {
		operands.clear();
	}

	// add one operand like A
	// Time: O(1)
	public void addOperand(String op) {
		if (op == null)
			return;
		op = op.trim();
		if (op.isEmpty())
			return;

		// avoid duplicates
		if (!contains(op)) {
			operands.insertFirst(op);
		}
	}

	// check if token is a valid operand
	// Time: O(n)
	public boolean contains(String token) {
		if (token == null)
			return false;
		token = token.trim();
		if (token.isEmpty())
			return false;

		return operands.contains(token);
	}

	// helper: return list as string for debugging
	// Time: O(n)
	public String toLine() {
		String res = "";
		DNode<String> curr = operands.getHead().getNext();
		while (curr != operands.getHead()) {
			res += curr.getData() + " ";
			curr = curr.getNext();
		}
		return res.trim();
	}

	// getter to traverse outside
	public CircularDoublyLinkedList<String> getOperandsList() {
		return operands;
	}
}
