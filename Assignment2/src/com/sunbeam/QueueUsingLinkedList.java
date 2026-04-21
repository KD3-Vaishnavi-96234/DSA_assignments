package com.sunbeam;

public class QueueUsingLinkedList {

	static class Node {
		int data;
		Node next;

		Node(int value) {
			data = value;
			next = null;
		}
	}

	private Node front;
	private Node rear;

	public QueueUsingLinkedList() {
		front = rear = null;
	}

	public boolean isEmpty() {
		return front == null;
	}

	public void add(int value) {
		Node newNode = new Node(value);

		if (rear == null) {
			front = rear = newNode;
		} else {
			rear.next = newNode;
			rear = newNode;
		}
	}

	public int remove() {
		if (isEmpty())
			return -1;

		int val = front.data;
		front = front.next;

		if (front == null)
			rear = null;

		return val;
	}

	public int peek() {
		if (isEmpty())
			return -1;
		return front.data;
	}

	public void display() {
		Node trav = front;
		while (trav != null) {
			System.out.print(trav.data + " -> ");
			trav = trav.next;
		}
		System.out.println("null");
	}
}