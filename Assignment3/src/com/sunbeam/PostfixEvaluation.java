package com.sunbeam;

import java.util.Stack;

public class PostfixEvaluation {

	public static int evaluate(String exp) {
		Stack<Integer> stack = new Stack<>();

		String[] tokens = exp.split(" ");

		for (String token : tokens) {

			if (isNumber(token)) {
				stack.push(Integer.parseInt(token));
			} else {
				int b = stack.pop();
				int a = stack.pop();

				int res = apply(a, b, token.charAt(0));
				stack.push(res);
			}
		}

		return stack.pop();
	}

	private static boolean isNumber(String s) {
		return s.matches("-?\\d+");
	}

	private static int apply(int a, int b, char op) {
		switch (op) {
		case '+':
			return a + b;
		case '-':
			return a - b;
		case '*':
			return a * b;
		case '/':
			return a / b;
		case '%':
			return a % b;
		}
		return 0;
	}

	public static void main(String[] args) {
		String exp = "10 20 + 5 *";
		System.out.println("Postfix Result: " + evaluate(exp));
	}
}