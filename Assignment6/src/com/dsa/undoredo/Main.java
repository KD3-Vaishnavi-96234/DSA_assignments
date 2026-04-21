package com.dsa.undoredo;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		UndoRedoManager manager = new UndoRedoManager();
		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\n--- Linked List with Undo/Redo ---");
			System.out.println("1. Add First | 2. Add Last | 3. Delete First");
			System.out.println("4. Undo      | 5. Redo     | 6. Display | 0. Exit");
			System.out.print("Select: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter value: ");
				manager.addFirst(sc.nextInt());
				break;
			case 2:
				System.out.print("Enter value: ");
				manager.addLast(sc.nextInt());
				break;
			case 3:
				manager.deleteFirst();
				break;
			case 4:
				manager.undo();
				break;
			case 5:
				manager.redo();
				break;
			case 6:
				manager.display();
				break;
			}
		} while (choice != 0);
		sc.close();
	}
}
