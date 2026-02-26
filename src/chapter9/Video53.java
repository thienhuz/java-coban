package chapter9;

import java.util.Scanner;

public class Video53 {
	public static void main(String[] args) {
		try {
			System.out.print("Nhap vao mot so: ");
			Scanner s = new Scanner(System.in);
			int x = s.nextInt();
			System.out.println("Ket qua: " + (10 / x));
		} catch (Exception e) {
			System.out.println("Sai");
		} finally {
			System.out.println("chay finallys");
		}
	}
}