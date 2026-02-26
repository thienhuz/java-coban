package String;

import java.util.ArrayList;
import java.util.Scanner;

public class ThucHien {
	public static void main(String[] args) {
		Student st1 = new Student("Nguyễn Hữu Thiện", "1");
		Student st2 = new Student("Lê Thi B", "2");
		Student st3 = new Student("Trần Hữu B", "3");
		Student st4 = new Student("Vương Tư T", "4");
		Student st5 = new Student("Gia Cát L", "5");
		ArrayList<Student> list = new ArrayList<Student>();
		list.add(st1);
		list.add(st2);
		list.add(st3);
		list.add(st4);
		list.add(st5);
		System.out.println("Danh sách sinh viên ban đầu:");
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		System.out.println("Nhập họ sinh viên muốn tìm: ");
		Scanner s = new Scanner(System.in);
		String name = s.nextLine();s
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).getName().contains(name)) {
				System.out.println(list.get(i));
			}
		}
	}
}
