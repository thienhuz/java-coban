package syperKeyword;

public class Chay {
	public static void main(String[] args) {
		SinhVienIt si = new SinhVienIt("22T1020751", "Nguyen Huu Thien", "Java", 0.1, 10);
		si.get();
		System.out.println(si.getId() + " " + si.getName() + " " + si.getLanguage() + " ");
	}
}
