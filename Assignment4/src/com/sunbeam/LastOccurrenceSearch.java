package com.sunbeam;

public class LastOccurrenceSearch {

	public static int lastOccurrence(int[] arr, int key) {

		int index = -1;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == key) {
				index = i;
			}
		}

		return index;
	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 2, 4, 2, 5 };

		System.out.println(lastOccurrence(arr, 2));
		System.out.println(lastOccurrence(arr, 4));
		System.out.println(lastOccurrence(arr, 10));
	}
}
