/*Q2. In singly linear linked list implement following operations. i. insert a new node after a given data ii.
insert a new node before a given data 
Q3. Write a function which will insert values in sorted order into linked list.*/

package com.sunbeam;

import java.util.Scanner;

public class SinglyLinkedLinkedList {
	static class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	Node head;

	SinglyLinkedLinkedList() {
		this.head = null;
	}

	public void insertAfter(int targetData, int newData) {
		Node newNode = new Node(newData);
		Node trav = head;
		if (head == null) {
			System.out.println("List is empty.");
			return;
		}
		if (head.data == targetData) {
			newNode.next = head.next;
			head.next = newNode;
			return;
		}
		while (trav != null) {
			if (trav.data == targetData) {
				newNode.next = trav.next;
				trav.next = newNode;
				return;
			}
			trav = trav.next;
		}
		System.out.println("Target data not found.");
	}

	public void insertBefore(int targetData, int newData) {
		Node newNode = new Node(newData);
		if (head == null) {
			System.out.println("List is empty.");
			return;
		}
		if (head.data == targetData) {
			newNode.next = head;
			head = newNode;
			return;
		}
		Node trav = head;
		while (trav.next != null) {
			if (trav.next.data == targetData) {
				newNode.next = trav.next;
				trav.next = newNode;
				return;
			}
			trav = trav.next;
		}
		System.out.println("Target data not found.");
  	}

	public void insertSorted(int newData) {
		Node newNode = new Node(newData);
		if (head == null || head.data >= newData) {
			newNode.next = head;
			head = newNode;
			return;
		}
		Node current = head;
		while (current.next != null && current.next.data < newData) {
			current = current.next;
		}
		newNode.next = current.next;
		current.next = newNode;
	}

	public void display() { 
		Node current = head;
		while (current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println();
	}

}
