package com.sunbeam;

public class FibbonacciSeries {

	public static int fib(int n) {
		if (n <= 1)
			return 1;
		return n * fib(n - 1);

	}

	public static void main(String[] args) {
		int i = fib(4);
		System.out.println(i);

	}
}
