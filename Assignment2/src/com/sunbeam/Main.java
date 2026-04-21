package com.sunbeam;

public class Main {
	public static void main(String[] args) {

		SinglyCircularListUsingTail list = new SinglyCircularListUsingTail();

		System.out.println("== Add First ==");
		list.addFirst(30);
		list.addFirst(20);
		list.addFirst(10);
		list.display();

		System.out.println("\n== Add Last ==");
		list.addLast(40);
		list.addLast(50);
		list.display();

		System.out.println("\n== Add Position ==");
		list.addPosition(25, 3);
		list.addPosition(5, 1);
		list.addPosition(60, 8);
		list.display();

		System.out.println("\n== Delete First ==");
		list.deleteFirst();
		list.display();

		System.out.println("\n== Delete Last ==");
		list.deleteLast();
		list.display();

		System.out.println("\n== Delete Position ==");
		list.deletePosition(3);
		list.display();

		list.deletePosition(1);
		list.display();

		StackUsingLinkedList stack = new StackUsingLinkedList();

		System.out.println("Pushing elements...");
		stack.push(10);
		stack.push(20);
		stack.push(30);

		stack.display();

		System.out.println("Top element: " + stack.peek());

		System.out.println("Popped: " + stack.pop());
		System.out.println("Popped: " + stack.pop());

		stack.display();

		QueueUsingLinkedList queue = new QueueUsingLinkedList();

		System.out.println("Adding elements...");
		queue.add(10);
		queue.add(20);
		queue.add(30);

		queue.display();

		System.out.println("Front element: " + queue.peek());

		System.out.println("Removed: " + queue.remove());
		System.out.println("Removed: " + queue.remove());

		queue.display();

	}
}
