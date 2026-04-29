//Name: Basel Najjar || ID: 1220073
package application;

public class ArrayQueue<T> {
	private Object[] items;// array used to store queue elements
	private int front;// index for the first item
	private int back;// index for the last item
	private int count;// so we now if its empty or full

	// constructor
	public ArrayQueue(int capacity) {
		if (capacity <= 0)
			throw new IllegalArgumentException("Capacity must be > 0");
		items = new Object[capacity];// create a list with fixed size capacity
		front = -1;// empty
		back = -1;// empty
		count = 0;// no items
	}

	// is empty
	public boolean isEmpty() {
		return count == 0;
	}

	// clear the queue
	// Time: O(1)
	public void clear() {
		front = -1;
		back = -1;
		count = 0;
	}

	// insert element at the back of the queue circular array
	// Time: O(1)
	public void enqueue(T data) {
		if (count == items.length)
			throw new IllegalStateException("Queue is full");

		back = (back + 1) % items.length; // circular move to avoid shifting
		items[back] = data;
		count++;

		// if first element front must point to it
		if (count == 1)
			front = back;
	}

	// Time: O(1)
	public T dequeue() {
		if (isEmpty())
			throw new IllegalStateException("Queue is empty");

		T removed = (T) items[front]; // cast
		items[front] = null; // for clearing
		front = (front + 1) % items.length;
		count--;

		// if its empty
		if (count == 0) {
			front = -1;
			back = -1;
		}
		return removed;
	}

	// get first item without deleting it
	// Time: O(1)
	public T front() {
		if (isEmpty())
			throw new IllegalStateException("Queue is empty");

		return (T) items[front];
	}

	// for stack using queue
	int getCount() {
		return count;
	}

}
