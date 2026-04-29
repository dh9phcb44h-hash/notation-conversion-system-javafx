//Name: Basel Najjar || ID: 1220073
package application;

public class CircularDoublyLinkedList<T> {

	private DNode<T> head; // dummy head

	// Time: O(1)
	public CircularDoublyLinkedList() {
		head = new DNode<>(null);
		head.setNext(head);
		head.setPrev(head);
	}

	// Time: O(1)
	public boolean isEmpty() {
		return head.getNext() == head;
	}

	// Time: O(1)
	public void clear() {
		head.setNext(head);
		head.setPrev(head);
	}

	// insert a new node after the dummy
	// update 4 pointers: newNode.next, newNode.prev, oldFirst.prev, dummy.next
	// time complexity: O(1)
	public void insertFirst(T data) {
		// create a new node
		DNode<T> newNode = new DNode<>(data);
		// link the new node to the list
		newNode.setNext(head.getNext());
		newNode.setPrev(head);
		// fix the old first node
		head.getNext().setPrev(newNode);
		// fix the dummy
		head.setNext(newNode);
	}

	// insert at end (before dummy)
	// Time: O(1)
	public void insertLast(T data) {
		DNode<T> newNode = new DNode<>(data);

		newNode.setNext(head);
		newNode.setPrev(head.getPrev());

		head.getPrev().setNext(newNode);
		head.setPrev(newNode);
	}

	// Time: O(n)
	public boolean contains(T data) {
		return findNode(data) != null;
	}

	// Time: O(n)
	public DNode<T> findNode(T data) {
		DNode<T> curr = head.getNext();
		while (curr != head) {
			if (curr.getData().equals(data))
				return curr;
			curr = curr.getNext();
		}
		return null;
	}

	// Time: O(1)
	private void deleteNode(DNode<T> node) {
		if (node == null || node == head)
			return;
		node.getPrev().setNext(node.getNext());
		node.getNext().setPrev(node.getPrev());
	}

	// Time: O(n)
	public boolean deleteByValue(T data) {
		DNode<T> node = findNode(data);
		if (node == null)
			return false;
		deleteNode(node);
		return true;
	}

	// return dummy head
	public DNode<T> getHead() {
		return head;
	}
}
