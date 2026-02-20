
public class SwapWithoutThirdVariable {

	public static void main(String[] args) {

		int a = 10;   // First variable
		int b = 20;   // Second variable

		// Print values before swapping
		System.out.println("Before Swap a = " + a + ", b = " + b);

		a = a + b;   // Step 1: Add both numbers and store in a  (a = 30)

		b = a - b;   // Step 2: Subtract original b from new a (b = 10)

		a = a - b;   // Step 3: Subtract new b from new a (a = 20)

		// Print values after swapping
		System.out.println("After Swap : a = " + a + " b = " + b);
	}
}

