package baihoc;

import java.util.Scanner;

public class Helloworld {
	public static void main(String[] args) {
//		Scanner s = new Scanner(System.in);
//		String name = s.nextLine();
//		int age = s.nextInt();
//		System.out.println(name);
//		System.out.println(age);
		Scanner d = new Scanner(System.in);
		int dai = d.nextInt();
		int rong = d.nextInt();
		int chuvi = (dai + rong) * 2;
		int dientich = dai * rong;
		int nhonhat = Math.min(dai, rong);
		System.out.println(chuvi);
		System.out.println(dientich);
		System.out.println(nhonhat);

	}
}
