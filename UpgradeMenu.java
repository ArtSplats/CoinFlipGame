package CoinFlipGame;

import java.util.Random;

public class UpgradeMenu extends Main{
	
	private static int monUpgrade = 0;
	private static int critChance = 0;
	private static int critMultiplier = 0;

	private static Random rand = new Random();
	
	public static void Upgrade() {
		
		System.out.println("-------------------");
		System.out.println("                   ");
		System.out.println("Money Upgrade:     " + monUpgrade + "/10");
		System.out.println("Critical Chance:   " + critChance + "/10");
		System.out.println("Critical Multiplier:   " + critMultiplier + "/10");
		System.out.println("                   ");
		System.out.println("-------------------");
		System.out.println("                   ");
		System.out.println("Cost: 27,000 money");
		System.out.println("                   ");
		System.out.println("What would you like to upgrade?");
		System.out.println("Type 1 for Money Upgrade, 2 for Critical Chance, 3 for Critical Multiplier, 4 for Head Chance");
		System.out.println("Money Upgrade Success Rate: " + (100 - (monUpgrade * 10)) + "%");
		System.out.println("Critical Chance Success Rate: " + (100 - (critChance * 10)) + "%");
		System.out.println("Critical Multiplier Success Rate: " + (100 - (critMultiplier * 10)) + "%");
	}
	
	public static boolean moneyUpgrade(int num) {
		
		if(monUpgrade >= 10) {
			return false;
		}
		boolean moneySucceedorFail = randChanceMoney(num);
		
		if(moneySucceedorFail == true) {
			monUpgrade++;
			return true;
		}
		return false;
	}
	
	public static boolean criticalChance(int num) {
		
		if(critChance >= 10) {
			return false;
		}
		boolean critChanceSucceedorFail = randCritChance(num);
		
		if(critChanceSucceedorFail == true) {
			critChance++;
			return true;
		}
		return false;
	}
	
	public static boolean criticalMultiplier(int num) {

		if(critMultiplier >= 10) {
			return false;
		}
		boolean critMultSucceedorFail = randCritMultiply(num);
		
		if(critMultSucceedorFail == true) {
			critMultiplier++;
			return true;
		}
		return false;
		
	}
	
	public static boolean randChanceMoney(int c) {
		
		int successChance = 100 - (monUpgrade * 10);
		
		int randNum = rand.nextInt(100) + 1;
		
		if(randNum <= successChance) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public static boolean randCritChance(int c) {
		
		int successChance = 100 - (critChance * 10);
		
		int randNum = rand.nextInt(100) + 1;
		
		if(randNum <= successChance) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public static boolean randCritMultiply(int c) {
		
		int successChance = 100 - (critMultiplier * 10);
		
		int randNum = rand.nextInt(100) + 1;
		
		if(randNum <= successChance) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public static boolean criticalHit() {
		
		double chance = UpgradeMenu.getCritChance();
		
		double randNum = rand.nextDouble();
		
		if(randNum < chance) {
			return true;
		}
		else {
			return false;
		}
	}
	
	//For the Money Upgrade, Upgrades the money each time by 1000
	public static int getMonUpgrade() {
		return monUpgrade;
	}
	
	public static double getCritChance() {
		return 0.05 + (critChance * 0.01);
	}
	
	public static double getCritMultiplier() {
		return 1.5 + (critMultiplier * 0.05);
	}

}
