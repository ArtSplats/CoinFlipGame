package CoinFlipGame;

import java.util.Random;

public class CoinInitialize {
	//Initialize Variables.
		private String faceValue;
		private static Random rand = new Random();
		private static Random facechance = new Random();
		private int moneyVal;
		//initialize face value
		public CoinInitialize() {
			
			faceValue = "Heads";
		}
		//Return faceValue
		public String getfaceValue() {
			return faceValue;
		}
		//set the face value
		public void setfaceValue(String sfv) {
			faceValue = sfv;
		}
		//Creates the flip function
		public void Flip() {
			
			String faces[] = {"Heads", "Tails"};
			String randomFace = faces[facechance.nextInt(faces.length)];
			
			faceValue = randomFace;
			
		}
		public void MoneyFlip() {
			
			//For Money Upgrade. Upgrades the moneyVal by 1000 per monUpgrade
			int starterMoney = 5000 + (UpgradeMenu.getMonUpgrade() * 1000) + Pathway.getMoneyBonus();
			moneyVal = starterMoney;
		}
		public int getmoneyValue() {
			
			return moneyVal;
		}
}
