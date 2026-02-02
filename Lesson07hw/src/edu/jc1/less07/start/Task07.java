package edu.jc1.less07.start;

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Task07 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		System.out.print("Введите размер массива N: ");
		int n = scanner.nextInt();
		int[] a = new int[n];

		for (int i = 0; i < n; i++) {
			a[i] = random.nextInt(100);
		}

		System.out.println("Исходный массив: " + Arrays.toString(a));

		System.out.print("Введите индекс L (от 0 до " + (n - 1) + "): ");
		int l = scanner.nextInt();
		System.out.print("Введите индекс R (от " + l + " до " + (n - 1) + "): ");
		int r = scanner.nextInt();

		int left = l;
		int right = r;

		while (left < right) {
			int temp = a[left];
			a[left] = a[right];
			a[right] = temp;

			left++;
			right--;
		}

		System.out.println("Массив после реверса подмассива от " + l + " до " + r + ":");
		System.out.println(Arrays.toString(a));

		scanner.close();

	}

}
