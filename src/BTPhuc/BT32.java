package BTPhuc;

import java.util.Scanner;

public class BT32 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Nhập vào một số: ");
		int n = s.nextInt();
		int sum = 0;
		int i = 1;
		while (n >= i) {
			sum += i;
			i++;
		}
		System.out.print("Tổng các số: " + sum);
	}
}
