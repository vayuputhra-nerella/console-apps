package myFirstJavaProject;

import java.util.Random;
import java.util.Scanner;

public class GuessTheRandom {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rd = new Random();

		System.out.println("------play guessing a number------");
		System.out.println("Guess the number between 1 to 100");
		String yn = "";

		do {
			int random = rd.nextInt(0, 100);
			int attempt = 1;
			int guess = 0;
			boolean won = false;
//			System.out.println(random);

			do {
				System.out.println("Guess the number:");
				guess = sc.nextInt();
				attempt++;

				if (guess > random) {
					System.out.println("Guessed number is greater");
					System.out.println("Failed");
				} else if (guess < random) {

					System.out.println("Guessed number is lesser");
					System.out.println("Failed ");
				} else {
					System.out.println("GREAT JOB , YOU WON!!!!!");
					won = true;
					break;
				}
			} while (attempt <= 3);

			if (won != true) {
				System.out.println("failed 3 attempts YOU LOST!!!");
			}

			System.out.println("Do you want to play again y->yes || n-> no");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));

		sc.close();
	}

}
