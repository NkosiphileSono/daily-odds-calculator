import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author prosper
 * @version calculate payout
 */
public class Main {
	public static void main(String[] args) {

		// Betting vaiables
		int deposit = 0;
		double dailyOdds = 0.0;
		int times = 0;
		double desiredPayOut = 0.0;

		char option = ' ';

		// get all required values from user
		try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
			// User chooses between A and B
			System.out
					.println("A) You want to know how much you will get after placing a series of bets with same odds."
							+ "\nB) You want to know how many series of bets you need with same odds to obtain certain payout.");
			String input = br.readLine().toUpperCase();
			if (input.isEmpty()) {
				throw new IllegalArgumentException("No option selected.");
			}
			option = input.charAt(0);

			switch (option) {
				case 'A':

					// read variables
					System.out.print("Enter deposit amount : ");
					deposit = Integer.parseInt(br.readLine());
					System.out.print("Enter desired daily odds : ");
					dailyOdds = Double.parseDouble(br.readLine());
					System.out.print("Enter how many times to place bet : ");
					times = Integer.parseInt(br.readLine());

					System.out.println();

					// Calculate payout after n times
					double payOut = calculatePayOut(deposit, dailyOdds, times);

					System.out.printf("Estimated payout after betting %d time(s) starting with R%d is R%.2f.", times,
							deposit, payOut);
					break;
				case 'B':

					// read variables
					System.out.print("Enter deposit amount : ");
					deposit = Integer.parseInt(br.readLine());
					System.out.print("Enter desired daily odds : ");
					dailyOdds = Double.parseDouble(br.readLine());
					System.out.print("Enter desired payout : ");
					desiredPayOut = Double.parseDouble(br.readLine());

					System.out.println();

					// Calculate number of bets for desired payout
					int numBets = calculateNumberOfBets(deposit, dailyOdds, desiredPayOut);

					System.out.printf("You need to bet atleast %d time(s) with R%d to obtain atmost payout of R%.2f.",
							numBets,
							deposit, desiredPayOut);
					break;
				default:
					throw new IllegalArgumentException("Unexpected value: " + option);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param deposit   initial stake amount
	 * @param dailyOdds prefered odds daily
	 * @param times     how many times to place bet
	 * @return potential payout
	 */
	private static double calculatePayOut(int deposit, double dailyOdds, int times) {
		// calculate first payout
		double potentialPay = deposit * dailyOdds;

		if (times <= 1) {
			return potentialPay;
		}

		for (int i = 1; i < times; i++) {
			// multiply potential payout with odds
			potentialPay *= dailyOdds;
		}

		return potentialPay;
	}

	/**
	 * 
	 * @param deposit   initial stake amount
	 * @param dailyOdds prefered odds daily
	 * @return number of times to bet to obtain desired payout
	 */
	private static int calculateNumberOfBets(int deposit, double dailyOdds, double payOut) {
		double potentialPayout = deposit;
		int count = 0;

		while (potentialPayout < payOut) {
			potentialPayout *= dailyOdds;
			count++;
		}

		return count;
	}
}
