package BT3;

import java.util.Scanner;

public class BT33 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n;
		do {
			System.out.print("Nhập vào một số: ");
			try {
				n = s.nextInt();

				if (n > 0) {
					System.out.printf("%d là số dương", n);
					break;
				} else {
					System.out.printf("%d không phải là số nguyên. Nhập lại.", n);
				}
			} catch (Exception e) {
				System.out.println("Bạn phải nhập vào số nguyên: ");
				s.nextLine();
			}
		} while (true);
		s.close();
	}
}
