package com.sunbeam;

public class StackUsingLinkedList {

	static class Node {
		int data;
		Node next;

		Node(int value) {
			data = value;
			next = null;
		}
	}

	private Node top;

	public StackUsingLinkedList() {
		top = null;
	}

	public boolean isEmpty() {
		return top == null;
	}

	// PUSH
	public void push(int value) {
		Node newNode = new Node(value);
		newNode.next = top;
		top = newNode;
	}

	public int pop() {
		if (isEmpty())
			return -1;

		int val = top.data;
		top = top.next;
		return val;
	}

	public int peek() {
		if (isEmpty())
			return -1;
		return top.data;
	}

	public void display() {
		Node trav = top;
		while (trav != null) {
			System.out.print(trav.data + " -> ");
			trav = trav.next;
		}
		System.out.println("null");
	}
}