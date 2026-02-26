package syperKeyword;

public class SinhVienIt extends SinhVien {
	private String language;

	public void get() {
		System.out.println("Chay cai nay");
		super.inFo();
	}

	public void inFo() {
		System.out.println("Chay ham o SinhVienIt");
	}

	public SinhVienIt(String id, String name, String language, double price, double tax) {
		super(id, name, price, tax);
		this.language = language;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	@Override
	void tinhDiem() {
		// TODO Auto-generated method stub

	}

}
