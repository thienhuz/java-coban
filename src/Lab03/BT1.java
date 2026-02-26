package Lab03;

import java.util.Scanner;

public class BT1 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Nhập vào 1 số nguyên: ");
		int n = s.nextInt();
		int count = 0;
		for (int i = 2; i < n - 1; i++) {
			if (n % i == 0) {
				count++;
				break;
			}
		}
		if (count == 0) {
			System.out.printf("%d là số nguyên tố", n);
		} else {
			System.out.printf("%d không phải là số nguyên tố", n);
		}
	}
}
