package edu.jc1.less07.start;

import java.util.Scanner;

public class Task01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Введите K = ");
		int K = sc.nextInt();

		int[] A = new int[] { 5, 22, 9, 3, 15, 7 };

		int N = A.length;
		K = K % N;

		System.out.print("\nИсходный массив: ");
		for (int i = 0; i < A.length; i++) {
			System.out.print(A[i]);
			if (i < A.length - 1) {
				System.out.print(", ");
			}
		}

		int[] result = new int[N];

		for (int i = 0; i < N; i++) {
			int newPosition = (i + K) % N;
			result[newPosition] = A[i];
		}

		System.out.println("\n");

		System.out.print("После сдвига: ");
		for (int i = 0; i < result.length; i++) {
			System.out.print(result[i]);
			if (i < result.length - 1) {
				System.out.print(", ");
			}
		}

	}

}
