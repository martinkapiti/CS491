import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class FactorialTest {

	@Test
	public void factorialOfZero() {
		assertEquals(1, Factorial.factorial(0));
	}

	@Test
	public void factorialOfOne() {
		assertEquals(1, Factorial.factorial(1));
	}

	@Test
	public void factorialOfFive() {
		assertEquals(120, Factorial.factorial(5));
	}

	@Test
	public void factorialOfTen() {
		assertEquals(3628800, Factorial.factorial(10));
	}
}
