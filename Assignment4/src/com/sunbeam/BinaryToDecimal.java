package com.sunbeam;

public class BinaryToDecimal {
	public static void binarytodecimal(int n) {
		if (n > 1)
			binarytodecimal(n / 2);

		System.out.print(n % 2);

	}
	public static void main(String[] args) {
		binarytodecimal(8);
	}

}
