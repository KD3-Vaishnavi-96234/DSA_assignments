
package com.sunbeam;

public class NthOccurrenceSearch {

	public static int findNthOccurrence(int[] arr, int key, int n) {

		int count = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == key) {
				count++;

				if (count == n)
					return i;
			}
		}

		return -1;
	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 2, 4, 2, 5 };

		System.out.println(findNthOccurrence(arr, 2, 1));
		System.out.println(findNthOccurrence(arr, 2, 2));
		System.out.println(findNthOccurrence(arr, 2, 3));
		System.out.println(findNthOccurrence(arr, 2, 4));
	}
}