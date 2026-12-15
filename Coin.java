package CoinFlipGame;

public class Coin {
	//Create coin object
	 private CoinInitialize Coin;
	 //Initializes them
	 public Coin() {
		 Coin = new CoinInitialize();
		 
	 }
	 //Calls the getfaceValue function from the CoinInitialize class and returns the face value
	 public String getFaceValue() {
		 return Coin.getfaceValue();
	 }
	 //Calls the Flip function from CoinInitialize class
	 public void flip() {
		 Coin.Flip();
	 }
	 public void moneyflip() {
		 Coin.MoneyFlip();
	 }
	 public int getMoneyValue() {
		 return Coin.getmoneyValue();
	 }
}
