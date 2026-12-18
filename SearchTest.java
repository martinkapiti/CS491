import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SearchTest {

	@Test
	public void findsFirstNumber() {
		int[] numbers = { 4, 8, 15, 16, 23, 42 };
		assertEquals(0, Search.search(numbers, 4));
	}

	@Test
	public void findsMiddleNumber() {
		int[] numbers = { 4, 8, 15, 16, 23, 42 };
		assertEquals(3, Search.search(numbers, 16));
	}

	@Test
	public void findsLastNumber() {
		int[] numbers = { 4, 8, 15, 16, 23, 42 };
		assertEquals(5, Search.search(numbers, 42));
	}

	@Test
	public void returnsMinusOneWhenNotFound() {
		int[] numbers = { 4, 8, 15, 16, 23, 42 };
		assertEquals(-1, Search.search(numbers, 7));
	}

	@Test
	public void returnsMinusOneForEmptyArray() {
		int[] numbers = {};
		assertEquals(-1, Search.search(numbers, 7));
	}
}
