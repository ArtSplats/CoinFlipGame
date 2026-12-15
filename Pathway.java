package CoinFlipGame;

public class Pathway extends Main {
	
	private static PathwayNode head;
	
	public static void InitializePathway() {
		//Create the Prosthetic Arm Upgrade Pathway
		
		// 1
		head = new PathwayNode("Strong Stability", "Increases stability and durability of your arm!", 100000);
		// 2
		head.next = new PathwayNode("Colored Paint", "Your prosthetic arm now has a fresh coat of paint!", 200000);
		// 3
		head.next.next = new PathwayNode("Scanner Vision", "Scan through buildings to detect entities!", 400000);
		// 4
		head.next.next.next = new PathwayNode("Laser Blasts", "Shoot lasers out of your hands (Proceed with caution)", 700000);
		// 5
	    head.next.next.next.next = new PathwayNode("Mounted Missiles", "Shoot missiles from your palms!", 1000000);
		// 6
		head.next.next.next.next.next = new PathwayNode("EMP emitters", "Generate electromagnetic pulses to disrupt targets!", 1200000);
		// 7
	    head.next.next.next.next.next.next = new PathwayNode("Flamethrower", "Equip a flamethrower to shoot flames!", 1500000);
		// 8
		head.next.next.next.next.next.next.next = new PathwayNode("Reflector Shield", "Deploy a holographic shield to reflect projectiles!", 2000000);
		// 9
	    head.next.next.next.next.next.next.next.next = new PathwayNode("Rocket Fist", "Equip rockets to propel you forward!!", 2500000);
		// 10
		head.next.next.next.next.next.next.next.next.next = new PathwayNode("Gravitational Pull", "Pull objects towards your grasp!", 3000000);
		
	}
	
	public static void prostheticPath() {
		//Traverse through pathway
		PathwayNode current = head;
		int num = 1;
		
		System.out.println("-------------------");
		System.out.println("PROSTHETIC ARM PATHWAY");
		System.out.println("-------------------");
		
		while(current != null) {
			System.out.println(num + ". " + current.name);
			System.out.println("Cost: " + current.cost);
			System.out.println("Ability: " + current.desc);
			
			if(current.unlocked == true) {
				System.out.println("Status: UNLOCKED");
			}
			else {
				System.out.println("Status: LOCKED");
			}
			System.out.println("-------------------");
			current = current.next;
			num++;
		}
	}
	
	public static int unlockNextUpgrade(int total) {
		PathwayNode current = head;
		
		//Skip the upgrades u have unlocked already
		while(current != null && current.unlocked == true) {
			current = current.next;
		}
		
		//Checks to see if all upgrades are unlocked
		if(current == null) {
			System.out.println("All upgrades are unlocked!");
			return total;
		}
		
		// Check if player has enough money
		if(total >= current.cost) {
			total -= current.cost;
			
			current.unlocked = true;
			
			System.out.println("Successfully unlocked: " + current.name);
		}
		else {
			System.out.println("You need more money!");
			System.out.println("Required: " + current.cost);
		}
		return total;
	}
	public static int getMoneyBonus() {
		//Once you have all unlockable upgrades, everytime you flip, you will get an extra 50K
		
		int bonus = 0;
		
		if(head.next.next.next.next.next.next.next.next.next.unlocked == true) {
			bonus += 50000;
		}
		return bonus;
	}
}
