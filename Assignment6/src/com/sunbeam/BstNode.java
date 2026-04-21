package com.sunbeam;

public class BstNode {

	static class Node {
		int data;
		Node left, right;

		Node(int value) {
			data = value;
			left = right = null;
		}
	}

	public int findLevel(Node root, int key) {

		int level = 0;

		while (root != null) {

			if (root.data == key)
				return level;

			else if (key < root.data)
				root = root.left;
			else
				root = root.right;

			level++;
		}

		return -1;
	}

}
