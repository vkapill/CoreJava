package in.co.rays;

public class FindSecondLargestArray {

	public static void main(String[] args) {

		int[] arr = { 100, 35, 1, 78, 50, 81 };

		int largestElement = 0;
		int secondLargestElement = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > largestElement) {

				largestElement = arr[i];

			}
		}

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > secondLargestElement && arr[i] < largestElement) {

				secondLargestElement = arr[i];

			}
		}

		System.out.println("Largest Element: " + largestElement);
		System.out.println("Second Largest Number: " + secondLargestElement);

	}
}
