package listClasses;

public class test {

	public static void main(String[] args) {
		BasicLinkedList<Integer> a = new BasicLinkedList<Integer>();
		a.addToFront(1);
		a.addToFront(10);
		a.addToFront(1);
		a.addToFront(2);
		a.addToFront(1);
		a.addToFront(1);
		a.addToFront(3);
		print(a);
		a.recursiveRemove(1, (Integer o1, Integer o2) -> o1-o2, a.head);
		print(a);
	}

	public static <T> void print(BasicLinkedList<T> list) {
		for(T a:list)
			System.out.print(a+" ");
		System.out.println();
	}
}
