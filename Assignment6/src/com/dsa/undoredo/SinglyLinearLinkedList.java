package com.dsa.undoredo;

public class SinglyLinearLinkedList {

	static class Node {

		private int data;
		private Node next;

		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	private Node head;

	public SinglyLinearLinkedList() {
		this.head = null;
	}

	public boolean isEmpty() {
		return head == null;
	}

	public void display() {
		if (head == null) {
			System.out.println("List is Empty");
			return;
		} else {
			Node trav = head;
			while (trav != null) {
				System.out.print(trav.data + " -> ");
				trav = trav.next;
			}
			System.out.println("null");
		}
	}

	public void addFirst(int value) {
		Node newNode = new Node(value);
		if (head == null) {
			head = newNode;
		} else {
			newNode.next = head;
			head = newNode;

		}
	}

	public void addLast(int value) {
		Node newNode = new Node(value);
		if (head == null) {
			head = newNode;
		} else {
			Node trav = head;
			while (trav.next != null) {
				trav = trav.next;
			}
			trav.next = newNode;
		}
	}

	public void addPosition(int pos, int value) {
		if (pos <= 1) {
			addFirst(value);
		} else {
			Node newNode = new Node(value);
			Node trav = head;
			for (int i = 1; i < pos - 1 && trav.next != null; i++) {
				trav = trav.next;
			}
			newNode.next = trav.next;
			trav.next = newNode;

		}

	}

	public void deleteFirst() {
		if (head == null) {
			System.out.println("List is Empty");
			return;
		} else {
			head = head.next;
		}
	}

	public void deleteLast() {
		if (head == null) {
			System.out.println("List is Empty");
			return;
		} else if (head.next == null) {
			head = null;
		} else {
			Node trav = head;
			while (trav.next.next != null) {
				trav = trav.next;
			}
			trav.next = null;
		}

	}

	public void deletePosition(int pos) {
		if (head == null) {
			System.out.println("List is Empty");
			return;
		} else if (pos <= 1) {
			deleteFirst();
		} else {
			Node trav = head;
			for (int i = 1; i < pos - 1 && trav.next != null; i++) {
				trav = trav.next;
			}
			if (trav.next != null)
				trav.next = trav.next.next;
		}

	}

	public int getHeadValue() {

		return head.data;
	}
}
