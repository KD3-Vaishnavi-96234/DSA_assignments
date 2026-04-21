package com.sunbeam;

import java.util.Scanner;

import com.sunbeam.SinglyLinkedLinkedList.Node;

public class Main {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		SinglyLinkedLinkedList list = new SinglyLinkedLinkedList();
		// Adding some initial nodes to the list
		list.head = new Node(10);
		list.head.next = new Node(20);
		list.head.next.next = new Node(30);

		System.out.println("Initial List:");
		list.display();

		System.out.print("Enter target data to insert after: ");
		int targetAfter = scanner.nextInt();
		System.out.print("Enter new data to insert after: ");
		int newDataAfter = scanner.nextInt();
		list.insertAfter(targetAfter, newDataAfter);

		System.out.println("List after inserting after:");
		list.display();

		System.out.print("Enter target data to insert before: ");
		int targetBefore = scanner.nextInt();
		System.out.print("Enter new data to insert before: ");
		int newDataBefore = scanner.nextInt();
		list.insertBefore(targetBefore, newDataBefore);

		System.out.println("List after inserting before:");
		list.display();

		System.out.print("Enter new data to insert in sorted order: ");
		int data = scanner.nextInt();
		list.insertSorted(data);
		list.display();
		scanner.close();
	}
}
