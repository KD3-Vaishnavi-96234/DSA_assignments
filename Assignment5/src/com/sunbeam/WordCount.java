package com.sunbeam;

import java.util.HashMap;
import java.util.Map;

public class WordCount {

	public static void countWords(String line) {

		HashMap<String, Integer> map = new HashMap<>();

		String[] words = line.split("\\s+");

		for (String word : words) {

			word = word.toLowerCase();

			map.put(word, map.getOrDefault(word, 0) + 1);
		}

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}

	public static void main(String[] args) {

		String line = "java is simple java is powerful java";

		countWords(line);
	}
}
