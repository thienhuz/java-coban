package Lab5;

import java.util.ArrayList;
import java.util.Scanner;

public class BT {
	public static void main(String[] args) {
		ArrayList<Double> list = new ArrayList<Double>();
		Scanner s = new Scanner(System.in);
		double sum = 0;
		while (true) {
			double x = s.nextDouble();
			list.add(x);
			s.nextLine();
			String v = s.nextLine();
			if (v.equals("N") || v.equals("n")) {
				break;
			}
		}
		System.out.println(list);
		for (int i = 0; i < list.size(); i++) {
			sum += list.get(i);
		}
		System.out.println("Tong la:" + sum);
	}
}
