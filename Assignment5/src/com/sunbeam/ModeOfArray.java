package com.sunbeam;

import java.util.HashMap;

public class ModeOfArray {

	public static int findMode(int[] arr) {

		HashMap<Integer, Integer> freq = new HashMap<>();

		int mode = arr[0];
		int maxCount = 0;

		for (int i = 0; i < arr.length; i++) {

			int count = freq.getOrDefault(arr[i], 0) + 1;
			freq.put(arr[i], count);

			if (count > maxCount) {
				maxCount = count;
				mode = arr[i];
			}
		}

		return mode;
	}

	public static void main(String[] args) {

		int[] arr = { 1, 3, 2, 3, 4, 3, 2, 2 };

		System.out.println(findMode(arr));
	}
}