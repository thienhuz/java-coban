package lab7;

public class Chay {
	public static void main(String[] args) {
		System.out.println("hehehe");
		SinhVienCoKhi ck = new SinhVienCoKhi(5, 6);
		System.out.println("Điểm cơ khí là: " + ck.getDiem());
		SinhVienIT it = new SinhVienIT(5, 5);
		System.out.println("Điểm it là: " + it.getDiem());
	}
}
