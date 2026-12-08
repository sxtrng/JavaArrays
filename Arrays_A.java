public class Arrays_A {
	public static void main(String[] args) {

		int[] a1 = {1, 10, 100, 1_000, 10_000};
		System.out.print("Array of integers: ");
		for (int a : a1) {
			System.out.print(a + " ");
		}
		System.out.println();


		String[] s1 = {
			"Arrays", "can", "hold", "any", "data", "type"
		};

		for (String word : s1) {
			System.out.print(word + " ");
		}
		System.out.println();

		int arraySize = a1.length;
		System.out.println("Size of a1: " + arraySize);

		arraySize = s1.length;
		System.out.println("Size of s1: " + arraySize);

	}
}