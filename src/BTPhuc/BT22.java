package BTPhuc;

import java.util.Scanner;

public class BT22 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Nhập vào một số: ");
		int n = s.nextInt();
		switch (n) {
		case 1: {
			System.out.println("Chủ Nhật");
			break;
		}
		case 2: {
			System.out.println("Thứ Hai");
			break;
		}
		case 3: {
			System.out.println("Thứ Ba");
			break;
		}
		case 4: {
			System.out.println("Thứ Tư");
			break;
		}
		case 5: {
			System.out.println("Thứ Năm");
			break;
		}
		case 6: {
			System.out.println("Thứ Sáu");
			break;
		}

		case 7: {
			System.out.println("Thứ Bảy");
			break;
		}
		default:
			System.out.println("Lỗi");
			break;
		}
	}

}
