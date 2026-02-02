package edu.jc1.less07.start;

import java.util.Scanner;

public class Task02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Введите размер массива n: ");
		int n = sc.nextInt();

		char A[] = new char[n];

		System.out.print("Введите символы: ");
		for (int i = 0; i < n; i++) {
			A[i] = sc.next().charAt(0);
		}

		System.out.print("Массив: ");
		for (int i = 0; i < A.length; i++) {
			System.out.print(A[i]);
		}

		boolean isPalindrome = true;

		for (int i = 0; i < A.length / 2; i++) {
			if (A[i] != A[A.length - 1 - i]) {
				isPalindrome = false;
				break;
			}
		}

		if (isPalindrome) {
			System.out.println("\nМассив является палиндромом");
		} else {
			System.out.println("\nМассив НЕ является палиндромом");
		}
	}
}