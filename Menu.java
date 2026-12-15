package CoinFlipGame;

public class Menu extends Main{
	
public static void menu() {
		
		System.out.println("Hello! Welcome to the Coin Flipper game! Keep flipping your coin to increase your money count!"
				+ "   \nUpgrade your coin to increase your money chance and amount of money you receive.");
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("Instructions: ");
		System.out.println(" ");
		System.out.println("   1. Press 'Enter' to keep flipping your coin. If you land on heads, you get 1.2 times the amount of your base money."
				+ "   \nLand on tails, you get only 0.6 times the amount of base money");
		System.out.println(" ");
		System.out.println("   2. Type 'u' or 'U' to go to the Upgrade menu. In the Upgrade menu, you can choose to upgrade your coin either"
				+ "   \nincrease the money (by percentage), the critical chance, the critical multiplier, and the head chance.");
		System.out.println(" ");
		System.out.println("   3. Type in 'exit' to exit out the game and stop everything.");
		System.out.println(" ");
		System.out.println("   4. Type 'm' or 'M' to go back to the home menu and read the instructions.");
		System.out.println(" ");
		System.out.println("Now type '1' to start! ");
		System.out.println(" ");
	}
}
