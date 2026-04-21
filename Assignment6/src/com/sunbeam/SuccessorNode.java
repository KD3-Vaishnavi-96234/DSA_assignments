package com.sunbeam;

public class SuccessorNode {

	static class Node {
		int data;
		Node left, right;

		Node(int value) {
			data = value;
			left = right = null;
		}
	}

	public Node inorderSuccessor(Node root, Node target) {

		Node successor = null;

		while (root != null) {

			if (target.data < root.data) {
				successor = root;
				root = root.left;
			} else {
				root = root.right;
			}
		}

		return successor;
	}

}
