package chapter8;

public interface IAnimal {
	public void Tiengkeu();

	public default void hehe() {
		System.out.println("oke");
	}
}
