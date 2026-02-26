package BTPhuc;

import java.util.Scanner;

public class BT21 {
	public static void main(String[] args) {
		System.out.print("Nhập vào 1 số nguyên: ");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		if (n % 2 == 0) {
			System.out.printf("%d là số chẵn", n);
		} else {
			System.out.printf("%d là số lẽ", n);
		}

	}
}
