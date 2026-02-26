package BTPhuc;

import java.util.Scanner;

public class BT31 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Nhập vào một số: ");
		int n = s.nextInt();
		for (int i = 1; i <= 10; i++) {
			System.out.printf("%d x %d = %d \n", n, i, n * i);
		}
	}
}
