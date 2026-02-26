package BTPhuc;

import java.util.Scanner;

public class BT33 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		do {
			System.out.print("Nhập vào một số: ");
			int n = s.nextInt();
			if (n > 0) {
				System.out.println("Là số nguyên dương");
				break;
			} else {
				System.out.println("Là số âm hoặc không phải số.Nhập lại");
			}
		} while (true);
	}
}
