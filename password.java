import java.util.Scanner;

public class Password_Generator {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String playAgain = "Y";

		String c = "abcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()`~<>,.;’:[]{}/|_+-=?";

		// allows user to generate multiple passwords
		while(playAgain.equalsIgnoreCase("Y")){
			
			// tracks how many of each individual element there are
			int let = 0;
			int num = 0;
			int ch = 0;
			int upL = 0;
			System.out.println("Please choose the length of your password (over 8)");
			int passLen = sc.nextInt();

			String password = "";
			do {
				int i = (int) ((Math.random() * (4 - 1 + 1)) + 1);
				if(i == 1) {
					// letter section
					int letterRange = (int) (Math.random() * (25 - 0 + 1)) + 0; // picks a letter
					char letter = c.charAt(letterRange);
					password += letter; // adds to password
					let++; } // adds 1 to 'let' to track that a lower case letter is in the password
				else if(i == 2) {
					// number section
					int numberRange = (int) (Math.random() * (35 - 26 + 1)) + 26;
					char number = c.charAt(numberRange);
					password += number;
					num++; }
				else if(i == 3) {
					// character section
					int characterRange = (int) (Math.random() * (64 - 36 + 1)) + 36;
					char character = c.charAt(characterRange);
					password += character;
					ch++; }
				else if(i == 4) {
					// upper case letter section
					int letterRange = (int) (Math.random() * (25 - 0 + 1)) + 0;
					char upperLetter = c.charAt(letterRange);
					String upperL = "" + upperLetter;
					password += upperL.toUpperCase();
					upL++;
				}
				// keeps the loop running until there is at least 1 of each element 
				// and the password matches the length the user provided
			}while(let < 1 || num < 1 || ch < 1 || upL < 1 || password.length() < passLen);

			// does it again
			System.out.println(password);
			System.out.print("\nWould you like to print a new password?");
			sc.nextLine();
			playAgain = sc.nextLine();

		}
	}



}
