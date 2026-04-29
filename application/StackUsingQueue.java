//Name: Basel Najjar || ID: 1220073

package application;

public class StackUsingQueue<T> {

	private ArrayQueue<T> q;//

	// constructor
	// Time: O(1)
	public StackUsingQueue(int capacity) {
		q = new ArrayQueue<>(capacity);// create a queue
	}

	// is empty
	public boolean isEmpty() {
		return q.isEmpty();
	}

	// is clear
	public void clear() {
		q.clear();
	}

	// pop from stack
	// Time: O(1)
	public T pop() {
		if (isEmpty())
			throw new IllegalStateException("Stack is empty");
		return q.dequeue();
	}

	// peek top of stack
	// Time: O(1)
	public T peek() {
		if (isEmpty())
			throw new IllegalStateException("Stack is empty");
		return q.front();
	}

	// push to stack
	// Time: O(n)
	public void push(T data) {
		// enqueue new element put at the last
		q.enqueue(data);

		// rotate old elements
		int n = q.getCount(); // number of elements
		for (int i = 0; i < n - 1; i++) {
			q.enqueue(q.dequeue());
		}
	}
}
