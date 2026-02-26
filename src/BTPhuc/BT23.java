package BTPhuc;

import java.util.Scanner;

public class BT23 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Nhập điểm toán: ");
		double toan = s.nextInt();
		System.out.print("Nhập điểm lý: ");
		double ly = s.nextInt();
		System.out.print("Nhập điểm hoá: ");
		double hoa = s.nextInt();
		double DTB = (toan + ly + hoa) / 3;
		if (DTB >= 8) {
			System.out.println("Giỏi");
		} else if (DTB >= 6.5 && DTB < 8) {
			System.out.println("Khá");
		} else if (DTB >= 5 && DTB < 6.5) {
			System.out.println("Trung Bình");
		} else {
			System.out.println("Yếu");
		}
	}
}
