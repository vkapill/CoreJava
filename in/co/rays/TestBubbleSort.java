package in.co.rays;

public class TestBubbleSort {

	public static void main(String[] args) {

		int[] arr = { 10, 3, 5, 1, 9, 8, 4, 2 };

		int temp = 0;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] < arr[i]) {

					temp = arr[j];

					arr[j] = arr[i];

					arr[i] = temp;
                }
			}
			System.out.println(arr[i]);
		}
	}
}
