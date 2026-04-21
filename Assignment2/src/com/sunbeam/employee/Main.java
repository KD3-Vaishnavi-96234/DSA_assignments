package com.sunbeam.employee;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		EmployeeLinkedList list = new EmployeeLinkedList();
		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\n--- Employee Management ---");
			System.out.println(
					"1. Add Employee\n2. Display All\n3. Search by Name\n4. Delete by ID\n5. Update Salary\n6. Sort by Salary\n0. Exit\n");
			System.out.print("Choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter ID, Name, Salary: ");
				list.addEmployee(new Employee(sc.nextInt(), sc.next(), sc.nextDouble()));
				break;
			case 2:
				list.display();
				break;
			case 3:
				System.out.print("Enter name to search: ");
				list.searchByName(sc.next());
				break;
			case 4:
				System.out.print("Enter ID to delete: ");
				list.deleteById(sc.nextInt());
				break;
			case 5:
				System.out.print("Enter ID and New Salary: ");
				list.updateSalary(sc.nextInt(), sc.nextDouble());
				break;
			case 6:
				list.sortBySalary();
				break;
			}
		} while (choice != 0);
		sc.close();
	}
}
