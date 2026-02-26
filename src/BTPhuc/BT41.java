package BTPhuc;

public class BT41 {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int sum = 0;
		int n = a.length;
		for (int i = 0; i < n + 1; i++) {
			sum += i;
		}
		System.out.println(sum);
		System.out.println(sum / n);
	}
}
