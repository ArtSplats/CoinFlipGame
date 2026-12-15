package CoinFlipGame;

import java.util.Scanner;

/* Ethan Gruen
 * 
 * Coin simulator game with upgrades for prosthetic arm 
 * 1. Press enter to flip coin
 * 2. Type in U or u for coin upgrade menu
 * 3. Type in 1, 2, or 3 for the designated upgrade
 * 4. Type in P or p for the Prosthetic arm pathway upgrades
 * 5. Try and collect all upgrades for your prosthetic arm.
 * 
 * 
 */

public class Main {
	
	public static void mainMenu() {
		
		System.out.println("Hello! Welcome to the Coin Flipper game! Keep flipping your coin to increase your money count!"
				+ "   \nUpgrade your coin to increase your money chance and amount of money you receive. Use your money to buy upgrades for your arm or /n unlock upgrades for your arm through the pathway");
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("Instructions: ");
		System.out.println(" ");
		System.out.println("   1. Press 'Enter' to keep flipping your coin. If you land on heads, you get 1.2 times the amount of your base money."
				+ "   \nLand on tails, you get only 0.6 times the amount of base money");
		System.out.println(" ");
		System.out.println("   2. Type 'u' or 'U' to go to the Upgrade menu. In the Upgrade menu, you can choose to upgrade your coin either"
				+ "   \nincrease the money (by percentage), the critical chance, and the critical multiplier.");
		System.out.println(" ");
		System.out.println("   3. Type in 'exit' to exit out the game and stop everything.");
		System.out.println(" ");
		System.out.println("   4. Type 'm' or 'M' to go back to the home menu and read the instructions.");
		System.out.println(" ");
		System.out.println("   5. Type 'p' or 'P' to go to the prosthetic pathway and unlock upgrades your prosthetic arm");
		System.out.println(" ");
		System.out.println("Now type '1' to start! ");
		System.out.println(" ");
	}
	
	public static void main(String args[]) {
		//Create the coin
		Coin coin = new Coin();
		//total variable
		int total = 0;
		int exit = 1;
		double HeadsMulti = 1.2;
		double TailsMulti = 0.6;
		
		// Call the menu
		mainMenu();
		
		//Call the Arm pathway
		Pathway.InitializePathway();
		
		try (Scanner scan = new Scanner(System.in)) {
			//Scan for num 1 input
			int start = scan.nextInt();
			
			if(start == 1) {
				System.out.println("You have began the game!");
				System.out.println(" ");
				System.out.println("Press enter to flip");
				//Keeps running til user types exit
				while(exit != 0) {
					
					//Scanner for upgrade
					Scanner coinUpgrade = new Scanner(System.in);
					//Scanner for flipping the coin
					String flip = scan.nextLine();
					
					coin.flip();
					coin.moneyflip();
					String coinFV = coin.getFaceValue();
					int coinMV = coin.getMoneyValue();
					
					if(flip.equals("M") || flip.equals("m")) {
						Menu.menu();
					}
					
					if(flip.equals("exit")) {
						exit = 0;
					}
					
					//Calls the Upgrade Menu
					if(flip.equals("U") || flip.equals("u")) {
						
						UpgradeMenu.Upgrade();
						
						int upgradeNumHolder = coinUpgrade.nextInt();
						
						//If total is greater than 27k, it runs the Upgrade Menu
						if(total >= 27000) {
							//If UpgradeNumber is 1 through 4 proceed
							if(upgradeNumHolder == 1) {
								boolean status = UpgradeMenu.moneyUpgrade(upgradeNumHolder);
								if(status == true) {
									System.out.println("Success!");
									//Subtracts 27k from total
									total -= 27000;
								}
								else {
									System.out.println("Failed!");
								}
							}
							else if(upgradeNumHolder == 2) {
								boolean status2 = UpgradeMenu.criticalChance(upgradeNumHolder);
								if (status2 == true) {
									System.out.println("Success!");
									//Subtracts 27k from total
									total -= 27000;
								}
								else {
									System.out.println("Failed!");
								}
							}
							else if(upgradeNumHolder == 3) {
								boolean status3 = UpgradeMenu.criticalMultiplier(upgradeNumHolder);
								if (status3 == true) {
									System.out.println("Success!");
									//Subtracts 27k from total
									total -= 27000;
								}
								else {
									System.out.println("Failed!");
								}
							}
							else {
								System.out.println("Exiting Upgrade Menu....");
							}
						}
						else {
							System.out.println("Sorry, you need more money!");
						}
					}
					//Calls the Prosthetic arm pathway
					if(flip.equals("P") || flip.equals("p")) {
						Pathway.prostheticPath();
						
						System.out.println("Do you want to unlock the next upgrade? (Y/N)?");
						
						String ans = scan.nextLine();
						
						if(ans.equalsIgnoreCase("Y")) {
							total = Pathway.unlockNextUpgrade(total);
						}
					}
					else if(flip.isEmpty()){
						
						if(coinFV.equals("Heads")) {
							coinMV = (int) (coinMV * HeadsMulti);
						}
						else if (coinFV.equals("Tails")) {
							coinMV = (int) (coinMV * TailsMulti);
						}
						//Check if a critical hit occurs
						boolean critHit = UpgradeMenu.criticalHit();
						
						if(critHit == true) {
							coinMV = (int) Math.round(coinMV * UpgradeMenu.getCritMultiplier());
							System.out.println("CRITICAL HIT!");
						}
						total += coinMV;
						System.out.println("You landed on " + coinFV + "! You made " + coinMV + " Total = " + total);
						
						
					}
					
				}
				
			}
			scan.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}


}
