package com.dsa.undoredo;

import java.util.Stack;

public class UndoRedoManager {
	private SinglyLinearLinkedList list = new SinglyLinearLinkedList();
	private Stack<Operation> undoStack = new Stack<>();
	private Stack<Operation> redoStack = new Stack<>();
	private final int MAX_HISTORY = 5; // Support at least 5 operations

	private void saveToUndo(Operation op) {
		if (undoStack.size() >= MAX_HISTORY) {
			undoStack.remove(0); // Maintain only the last 5 operations
		}
		undoStack.push(op);
		redoStack.clear(); // New actions invalidate the redo history
	}

	public void addFirst(int val) {
		list.addFirst(val);
		saveToUndo(new Operation("ADD_FIRST", val));
	}

	public void addLast(int val) {
		list.addLast(val);
		saveToUndo(new Operation("ADD_LAST", val));
	}

	public void deleteFirst() {
		if (list.isEmpty())
			return;
		int val = list.getHeadValue(); // Required: list must provide its current head value
		list.deleteFirst();
		saveToUndo(new Operation("DELETE_FIRST", val));
	}

	public void undo() {
		if (undoStack.isEmpty()) {
			System.out.println("Nothing to undo.");
			return;
		}
		Operation op = undoStack.pop();
		redoStack.push(op);

		// Perform the inverse action
		switch (op.action) {
		case "ADD_FIRST":
			list.deleteFirst();
			break;
		case "ADD_LAST":
			list.deleteLast();
			break;
		case "DELETE_FIRST":
			list.addFirst(op.value);
			break;
		case "DELETE_LAST":
			list.addLast(op.value);
			break;
		}
	}

	public void redo() {
		if (redoStack.isEmpty()) {
			System.out.println("Nothing to redo.");
			return;
		}
		Operation op = redoStack.pop();
		undoStack.push(op);

		// Re-apply the original action
		switch (op.action) {
		case "ADD_FIRST":
			list.addFirst(op.value);
			break;
		case "ADD_LAST":
			list.addLast(op.value);
			
			break;
		case "DELETE_FIRST":
			list.deleteFirst();
			break;
		case "DELETE_LAST":
			list.deleteLast();
			break;
		}
	}

	public void display() {
		list.display();
	}
}
