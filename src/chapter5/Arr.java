package chapter5;

import java.util.ArrayList;
import java.util.Scanner;

public class Arr {
	public static void main(String[] args) {
		int a;
		ArrayList<Object> a1 = new ArrayList<Object>();
		System.out.println("run ");
//		a1.add(10);
//		a1.add("vail");
//		System.out.println(a1);
//		System.out.println("vaix l");
		Scanner r = new Scanner(System.in);
		System.out.print("Nhập vào độ dài của mảng: ");
		int n = r.nextInt();
		for (int i = 0; i < n; i++) {
			int s = r.nextInt();
			a1.add(s);
		}
		a1.remove(3);
		System.out.print(a1);
	}
}
