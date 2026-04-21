package com.sunbeam.employee;

public class EmployeeLinkedList {
	static class Node {
		Employee data;
		Node next;

		public Node(Employee e) {
			this.data = e;
			this.next = null;
		}
	}

	private Node head;

	public EmployeeLinkedList() {
		this.head = null;
	}

	public boolean isEmpty() {
		return head == null;
	}

	public void addEmployee(Employee e) {
		Node newNode = new Node(e);
		if (head == null) {
			head = newNode;
		} else {
			Node trav = head;
			while (trav.next != null) {
				trav = trav.next;
			}
			trav.next = newNode;
			System.out.println("Employee Added");
		}
	}

	public void display() {
		if (head == null) {
			System.out.println("No employees in the list");
			return;
		} else {
			Node trav = head;
			while (trav != null) {
				System.out.println(trav.data);
				trav = trav.next;
			}
		}
	}

	public void searchByName(String name) {
		if (head == null) {
			System.out.println("No employees in the list");
			return;
		} else {
			Node trav = head;
			boolean found = false;
			while (trav != null) {
				if (trav.data.getName().equalsIgnoreCase(name)) {
					System.out.println("Employee found: " + trav.data);
					found = true;
				}
				trav = trav.next;

			}
			if (!found)
				System.out.println("no employee found");
		}

	}

	public void deleteById(int id) {
		if (head == null) {
			System.out.println("No employees in the list");
			return;
		}
		if (head.data.getEmpid() == id) {
			head = head.next;
			System.out.println("Employee deleted.");
			return;
		} else {
			Node trav = head;
			while (trav.next != null && trav.next.data.getEmpid() != id) {
				trav = trav.next;
			}
			if (trav.next != null) {
				trav.next = trav.next.next;
				System.out.println("Employee deleted");
			} else
				System.out.println("ID not found");
		}
	}

	public void updateSalary(int id, double newSalary) {
		Node trav = head;
		while (trav != null) {
			if (trav.data.getEmpid() == id) {
				trav.data.setSalary(newSalary);
				System.out.println("Salary updated.");
				return;
			}
			trav = trav.next;
		}
		System.out.println("Employee ID not found.");

	}

	public void sortBySalary() {
		if (head == null || head.next == null)
			return;
		boolean swapped;
		do {
			swapped = false;
			Node current = head;
			while (current.next != null) {
				if (current.data.getSalary() > current.next.data.getSalary()) {
					Employee temp = current.data;
					current.data = current.next.data;
					current.next.data = temp;
					swapped = true;
				}
				current = current.next;
			}
		} while (swapped);
		System.out.println("Employees sorted by salary.");
	}
}
