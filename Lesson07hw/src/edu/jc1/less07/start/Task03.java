package edu.jc1.less07.start;

public class Task03 {

	public static void main(String[] args) {

		int A[] = new int[] { -1, 2, 4, 5 };
		int B[] = new int[] { -2, 3, 6, 7, 9 };

		int N = A.length;
		int M = B.length;

		int C[] = new int[N + M];

		int i = 0;
		int j = 0;

		for (i = 0; i < N; i++) {
			C[i] = A[i];
		}

		for (j = 0; j < M; j++) {
			C[N + j] = B[j];
		}

		for (i = 0; i < C.length - 1; i++) {
			for (j = 0; j < C.length - 1 - i; j++) {
				if (C[j] > C[j + 1]) {
					int temp = C[j];
					C[j] = C[j + 1];
					C[j + 1] = temp;
				}
			}
		}

		for (i = 0; i < C.length; i++) {
			System.out.print(C[i]);
			if (i < C.length - 1) {
				System.out.print(", ");
			}
		}

		System.out.println("\n-----------------------------------");

		int D[] = new int[N + M];

		int k = 0;
		i = 0;
		j = 0;

		while (i < N && j < M) {
			if (A[i] <= B[j]) {
				D[k] = A[i];
				i++;
			} else {
				D[k] = B[j];
				j++;
			}
			k++;
		}

		while (i < N) {
			D[k] = A[i];
			i++;
			k++;
		}

		while (j < M) {
			D[k] = B[j];
			j++;
			k++;
		}

		for (i = 0; i < D.length; i++) {
			System.out.print(D[i]);
			if (i < D.length - 1) {
				System.out.print(", ");
			}
		}

	}
}
