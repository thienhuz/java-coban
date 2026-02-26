package BT3;

import java.util.Scanner;

public class vc {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Nhập vào một số: ");
		int n = s.nextInt();
		s.nextLine();
		System.out.print("Nhập vào một kí tự");
		String st = s.nextLine();
		System.out.println(n);
		System.out.println(st);
	}
}
