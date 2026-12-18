import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class FibonacciTest {

	@Test
	public void fibonacciOfZero() {
		assertEquals(0, Fibonacci.fibonacci(0));
	}

	@Test
	public void fibonacciOfOne() {
		assertEquals(1, Fibonacci.fibonacci(1));
	}

	@Test
	public void fibonacciOfTwo() {
		assertEquals(1, Fibonacci.fibonacci(2));
	}

	@Test
	public void fibonacciOfTen() {
		assertEquals(55, Fibonacci.fibonacci(10));
	}
}
