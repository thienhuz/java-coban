package chapter9;

import java.util.Scanner;

public class Video52 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		while (true) {
			System.out.print("Nhập vào một số: ");
			try {
				int x = s.nextInt();
				try {
					System.out.println("kết quả: " + (10 / x));
					break;
				} catch (Exception e) {
					System.out.println("run erros x = " + x);
				}

			} catch (Exception e) {
				System.out.println("erros");
				s.next();
			}
		}

	}
}
