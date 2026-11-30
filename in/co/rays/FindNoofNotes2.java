package in.co.rays;

import java.util.Scanner;

public class FindNoofNotes2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[] notes = { 500, 200, 100, 50, 20, 10, 5 };
		int[] notesCount = new int[notes.length];

		System.out.println("Enter Debit Amount");
		int amount = sc.nextInt();

		int debit = 0;

		for (int i = 0; i < notes.length; i++) {

			while (debit + notes[i] <= amount) {

				debit = debit + notes[i];
				notesCount[i]++;

			}

		}
		for (int i = 0; i < notes.length; i++) {
			System.out.println("no of rs " + notes[i] + " notes: " + notesCount[i]);
		}
	}

}
