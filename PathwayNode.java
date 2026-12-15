package CoinFlipGame;

public class PathwayNode {
	String name;
	String desc;
	int cost;
	boolean unlocked;
	
	PathwayNode next;
	
	public PathwayNode(String name, String desc, int cost) {
		
		this.name = name;
		this.desc = desc;
		this.cost = cost;
		this.unlocked = false;
		this.next = null;
		
	}
}
