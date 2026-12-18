public class Fibonacci {

	public static long fibonacci(int position) {
		if (position <= 1) {
			return position;
		}
		return fibonacci(position - 1) + fibonacci(position - 2);
	}
}
