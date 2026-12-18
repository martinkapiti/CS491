public class Search {

	public static int search(int[] numbers, int target) {
		for (int index = 0; index < numbers.length; index++) {
			if (numbers[index] == target) {
				return index;
			}
		}
		return -1;
	}
}
