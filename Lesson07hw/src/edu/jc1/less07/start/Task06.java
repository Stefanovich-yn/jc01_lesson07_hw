package edu.jc1.less07.start;

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Task06 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		System.out.print("Введите размер массива N: ");
		int n = scanner.nextInt();

		int[] a = new int[n];
		for (int i = 0; i < n; i++) {
			a[i] = random.nextInt(10) + 1;
		}
		System.out.println("Исходный массив A: " + Arrays.toString(a));

		int[] temp = new int[n];
		int uniqueCount = 0;

		for (int i = 0; i < n; i++) {
			int currentElement = a[i];
			boolean isDuplicate = false;

			for (int j = 0; j < uniqueCount; j++) {
				if (temp[j] == currentElement) {
					isDuplicate = true;
					break;
				}
			}

			if (!isDuplicate) {
				temp[uniqueCount] = currentElement;
				uniqueCount++;
			}
		}

		int[] b = new int[uniqueCount];
		for (int i = 0; i < uniqueCount; i++) {
			b[i] = temp[i];
		}

		System.out.println("Массив B: " + Arrays.toString(b));

		scanner.close();

	}

}
