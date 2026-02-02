package edu.jc1.less07.start;

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Task05 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		System.out.print("Введите размер массива N: ");
		int n = scanner.nextInt();

		System.out.print("Введите максимальное значение числа K: ");
		int k = scanner.nextInt();

		int[] a = new int[n];
		for (int i = 0; i < n; i++) {
			a[i] = random.nextInt(k) + 1;
		}

		System.out.println("Массив A: " + Arrays.toString(a));

		int[] f = new int[k + 1];

		for (int i = 0; i < a.length; i++) {
			int value = a[i];
			f[value]++;
		}

		System.out.println("\nЧастота появления чисел:");
		for (int i = 1; i <= k; i++) {
			if (f[i] > 0) {
				System.out.println("Число " + i + " встретилось: " + f[i] + " раз(а)");
			}
		}

		scanner.close();

	}

}
