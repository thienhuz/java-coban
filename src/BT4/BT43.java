package BT4;

import java.util.ArrayList;
import java.util.Scanner;

public class BT43 {
	public static void main(String[] args) {
		ArrayList<String> A = new ArrayList<String>();
		Scanner s = new Scanner(System.in);
		System.out.println("Thêm 3 tên sinh viên vào danh sách:");
		A.add("Nguyễn Hữu Thiện");
		A.add("Nguyễn Văn D");
		A.add("Trần Thị B");
		System.out.println(A);
		System.out.println("Danh sách sinh viên sau khi xoá 1 tên bất kì:");
		A.remove("Nguyễn Văn D");
		System.out.println(A);
		System.out.println("Tìm kiếm sinh viên: ");
		System.out.print("Nhập một tên sinh viên bất kì: ");
		String st = s.nextLine();
		boolean check = false;
		for (int i = 0; i < A.size(); i++) {
			if (A.get(i).toLowerCase().contains(st.toLowerCase())) {
				System.out.println("Tìm thấy sinh viên: " + A.get(i));
				check = true;
				break;
			}
		}
		if (!check) {
			System.out.println("Không tìm thấy sinh viên!");
		}
		System.out.print("Nhập tên sinh viên muốn sửa: ");
		String sua = s.nextLine();
		for (int i = 0; i < A.size(); i++) {
			if (A.get(i).toLowerCase().contains(sua.toLowerCase())) {
				A.remove(A.get(i));
			}
		}
		System.out.print("Sửa lại thành: ");
		String them = s.nextLine();
		A.add(them);
		System.out.println(A);
	}
}
