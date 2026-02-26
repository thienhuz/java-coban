package String;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {
	public static void main(String[] args) {
		Pattern p = Pattern.compile("Cặt", Pattern.CASE_INSENSITIVE);
		Matcher m = p.matcher("Nguyễn Hữu Thiện");
		boolean t = m.find();
		if (t) {
			System.out.println("Đúng");
		} else {
			System.out.println("Sai");
		}
	}
}
