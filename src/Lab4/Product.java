package Lab4;

public class Product {
	private String name;
	private double price;
	private double tax;

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product(String name, double price, double tax) {
		super();
		this.name = name;
		this.price = price;
		this.tax = tax;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getTax() {
		return tax;
	}

	public void setTax(double tax) {
		this.tax = tax;
	}

	public Product nhapThongTin(String name, double Pirce, double Tax) {
		Product pr = new Product(name, Pirce, Tax);
		return pr;
	}

	public void inThongTin(Product pr) {
		System.out.println("Tên sản phẩm: " + pr.getName());
		System.out.println("Giá sản phẩm: " + pr.getPrice());
		System.out.println("Thuế sản phẩm: " + pr.getTax());
	}

	public double getTaxPrice(double prince, double tax) {
		return price * tax;
	}

	public static void main(String[] args) {

	}
}
