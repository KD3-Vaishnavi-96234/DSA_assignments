//4. Implement singly linked linked list using head and tail pointer
package com.sunbeam;

public class SinglyLinkedListOptional {
	static class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	Node head;
	Node tail;

	SinglyLinkedListOptional() {
		this.head = null;
		this.tail = null;
	}

	public void addFirst(int value) {
		Node newNode = new Node(value);
		if (head == null)
			head = tail = newNode;
		else {
			newNode.next = head;
			head = newNode;
		}
	}

	public void addLast(int value) {
		Node newNode = new Node(value);
		if (head == null)
			head = tail = newNode;
		else {
			tail.next = newNode;
			tail = newNode;
		}
	}

	public void addPosition(int value, int pos) {
		Node newNode = new Node(value);
		if (pos <= 1 || head == null) {
			addFirst(value);
			return;
		}

		Node trav = head;

		for (int i = 1; i < pos - 1 && trav.next != null; i++) {
			trav = trav.next;
		}

		newNode.next = trav.next;
		trav.next = newNode;

		if (newNode.next == null) {
			tail = newNode;
		}
	}

	public void deleteFirst() {
		if (head == null)
			return;

		head = head.next;

		if (head == null) {
			tail = null;
		}
	}

	public void deleteLast() {
		if (head == null)
			return;

		if (head.next == null) {
			head = tail = null;
			return;
		}

		Node trav = head;

		while (trav.next != tail) {
			trav = trav.next;
		}

		trav.next = null;
		tail = trav;
	}

	public void deleteAtPosition(int pos) {
		if (head == null)
			return;
		if (pos <= 1) {
			head = head.next;
			if (head == null) {
				tail = null;
			}
			return;
		}
		Node trav = head;
		for (int i = 1; i < pos - 1 && trav.next != null; i++) {
			trav = trav.next;
		}
		Node temp = trav.next;
		if (temp == null)
			return;
		trav.next = temp.next;
		if (trav.next == null) {
			tail = trav;
		}
	}

	public void display() {
		Node trav = head;

		while (trav != null) {
			System.out.print(trav.data + " -> ");
			trav = trav.next;
		}

		System.out.println("null");
	}
}
