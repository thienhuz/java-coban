package BTLab2;

import java.util.Scanner;

public class PT1An {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Nhập vào số nguyên a: ");
		double a = s.nextInt();
		System.out.print("Nhập vào số nguyên b: ");
		double b = s.nextInt();
		if (a == 0 && b == 0) {
			System.out.println("Phương trình vô số nghiệm");
		} else if (a == 0 && b != 0) {
			System.out.println("Phương trình vô nghiệm");
		} else {
			double x = (float) -b / a;
			System.out.println("Nghiệm của phương trình là: " + x);
		}
		s.close();
	}
}
