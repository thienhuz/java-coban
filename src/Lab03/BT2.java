package Lab03;

import java.util.Scanner;

public class BT2 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Nhập vào 1 số nguyên: ");
		int x = s.nextInt();
		for (int i = 1; i <= 10; i++) {

			System.out.printf("%d x %d = %d", x, i, x * i);
			System.out.print("\n");
		}
	}
}
