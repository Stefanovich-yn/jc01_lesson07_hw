package edu.jc1.less07.start;

public class Task04 {

	public static void main(String[] args) {

		int[] A = new int[] { -5, 22, 9, 3, 15, 7 };
		int N = A.length;
		int max = 0;
		int secMax = 0;

		for (int i = 0; i < N; i++) {
			if (max < A[i]) {
				max = A[i];
			}
		}

		for (int i = 0; i < N; i++) {
			if (A[i] > secMax && A[i] < max) {
				secMax = A[i];
			}
		}

		System.out.println("Второй по величине элемент массива: " + secMax);

		System.out.println("-----------------------------------");

		max = 0;
		secMax = 0;

		for (int i = 0; i < N; i++) {
			if (A[i] > max) {
				secMax = max;
				max = A[i];
			} else if (A[i] > secMax && A[i] != max) {
				secMax = A[i];
			}
		}

		System.out.println("Второй по величине элемент массива: " + secMax);

	}

}
