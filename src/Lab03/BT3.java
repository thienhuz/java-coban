package Lab03;

import java.util.Arrays;
import java.util.Scanner;

public class BT3 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Nhập vào 1 số nguyên: ");
		int n = s.nextInt();
		int[] a = new int[n];
		int min = 9999999, max = -9999999;
		for (int i = 0; i < n; i++) {
			a[i] = s.nextInt();
		}
//		for (int i = 0; i < a.length; i++) {
//			System.out.println(a[i]);
//		}
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}
		}
		for (int i = 0; i < a.length; i++) {
			if (a[i] < min) {
				min = a[i];
			}
		}
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		System.out.println("Phần tử lớn nhất: " + max);
		System.out.println("Phần tử bé nhất: " + min);
	}
}
