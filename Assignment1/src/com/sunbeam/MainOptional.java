package com.sunbeam;

public class MainOptional {
	public static void main(String[] args) {
		SinglyLinkedListOptional list = new SinglyLinkedListOptional();
		list.addFirst(30);
		list.addFirst(20);
		list.addFirst(10);
		list.display();

		list.addLast(40);
		list.addFirst(60);
		list.display();

		list.addPosition(50, 5);
		list.display();

		list.deleteAtPosition(5);
		list.display();

		list.deleteFirst();
		list.display();

		list.deleteLast();
		list.display();
	}

}
