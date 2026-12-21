import java.util.*;

public class Store {
	private Scanner scanner = new Scanner(System.in);
	private String[] packsName = {"Card Pack(3)", "Jumbo Card Pack(4)", "Planet Pack(4)","Jumbo Planet Pack(6)", "Empty"};
	private String[] jokerName = {"Joker", "Greedy Joker", "Lusty Joker","Wrathful Joker","Gluttonous Joker", "Jolly Joker", "Zanny Joker", "Mad Joker", "Crazy Joker", "Droll Joker", "Sly Joker", "Willy Joker", "Clever Joker","Devious Joker", "Crafty Jocker","Half Joker", "Four Finger", "Credit Card", "Banner","Mystic Summit","Loyalty Card","Misprint","Dusk", "Raised Fist", "Chaos the Clown", "Fibonacci","Empty"};
	//Get to later (Mime, ceromonial dagger, 8 ball)
	private int[] packs = new int[3];
	private int[] joker = new int[3];

	private ArrayList<Card> selectedCard = new ArrayList<>();
	private int coin = 0;
	private Score score = new Score();
	private int rerollCost = 1;
	private int count = 0;
	private int maxBench = 5;
	private boolean creditCard = false;

	public Store() { 
		;
	}

	public int openStore(int coin) {
	rerollCost = 1;
	this.coin = coin;
	selectedCard.clear();

	for(String s : Score.jokerBench){
		if(s.equals("Credit Card")){
			creditCard = true;
		}
	}
	if(creditCard){
		coin += 20;
	}

	System.out.println("Card Shop");
	System.out.println("| Reroll(" + rerollCost + "): 7 | Leave Shop: 0 | Coin: " + this.coin + " |");
	int input = 1;
	reroll();
	while (input != 0) {
		System.out.print("| " + jokerName[joker[0]] + " (1) | " + jokerName[joker[1]] + " (2) | " + jokerName[joker[2]] + " (3)|\n");
		System.out.print("| " + packsName[packs[0]] + " (4) | " + packsName[packs[1]] + " (5) | " + packsName[packs[2]] + " (6)|: ");
		input = scanner.nextInt();
		if (input == 7) {
			if (this.coin > rerollCost - 1) {
				reroll();
				rerollCost++;
			}
		} 
		else if (input >= 4 && input <= 6) {
			buyPacks(input);
		}
		else if (input >= 1 && input <= 3) {
			buyJoker(input);
		}
	}
	if(creditCard){
		coin -= 20;
	}
	return this.coin;
}

public void buyPacks(int input) {
	int packSlot = input - 4;
	if ("Card Pack(3)".equals(packsName[packs[packSlot]])) {
		cardPack();
		packs[packSlot] = 4;
	} else if ("Jumbo Card Pack(4)".equals(packsName[packs[packSlot]])) {
		jumboCardPack();
		packs[packSlot] = 4;
	} else if ("Planet Pack(4)".equals(packsName[packs[packSlot]])) {
		planetPack();
		packs[packSlot] = 4;
	} else if ("Jumbo Planet Pack(6)".equals(packsName[packSlot])) {
		jumboPlanetPack();
		packs[packSlot] = 4;
	}
}
public void buyJoker(int input) {
	int jokerSlot = input - 1;
	int jokerIndex = joker[jokerSlot];
	int emptyIndex = jokerName.length - 1;

	if (jokerIndex == emptyIndex) {
		System.out.println("That joker slot is empty.");
		return;
	}
	else if("Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Greedy Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Lusty Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Wrathful Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Gluttonous Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Jolly Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Zany Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Mad Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Droll Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Gluttonous Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Sly Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Willy Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Clever Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Devious Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Crafty Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Half Joker".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Joker Stencil".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Four Finger".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Credit Card".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
		creditCard = true;
	}
	else if("Banner".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	} 
	else if("Mystic Summit".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
		
	}
	else if("Loyalty Card".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Misprint".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Dusk".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Raised Fist".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Chaos the Clown".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}
	else if("Fibonacci".equals(jokerName[joker[jokerSlot]])){
		Score.jokerBench.add((jokerName[joker[jokerSlot]]));
		joker[jokerSlot] = emptyIndex;
	}


	if(Score.jokerBench.size() > maxBench){
		Score.jokerBench.remove(Score.jokerBench.size()-1);
		System.out.println("You have too many jokers");
	}
	
}


	

	public void cardPack() {
		if (coin >= 3) {
			Card[] choices = new Card[3];
			for (int x = 0; x < choices.length; x++) {
				choices[x] = new Card((int) (Math.random() * 4) + 1, (int) (Math.random() * 13) + 1);
				System.out.print("| " + choices[x].returnValue() + " (" + x + ") |");
			}
			System.out.print(": ");
			int input = scanner.nextInt();
			addCard(choices[input]);
			System.out.println("-----------------------------------------------------------------");
			coin -= 3;
		} 
		else {
			System.out.println("You cannot afford this");
		}
	}

	public void planetPack() {
		String[] planetName = {"Pluto", "Mercury", "Uranus", "Venus", "Saturn", "Jupiter","Earth","Mars", "Neptune"};
		String[] planetNameChoices = new String[3];
		if (coin >= 4) {
			for (int x = 0; x < planetNameChoices.length; x++) {
				int z = (int) (Math.random() * planetName.length);
				planetNameChoices[x] = planetName[z];
				System.out.print("| " + planetNameChoices[x] + " (" + x + ") |");
			}
			System.out.print(": ");
			int input = scanner.nextInt();
			if ("Pluto".equals(planetNameChoices[input])) {
				pluto();
			}
			else if ("Mercury".equals(planetNameChoices[input])) {
				mercury();
			}
			else if ("Uranus".equals(planetNameChoices[input])) {
				uranus();
			}
			else if ("Venus".equals(planetNameChoices[input])) {
				venus();
			}
			else if ("Saturn".equals(planetNameChoices[input])) {
				saturn();
			}
			else if ("Jupiter".equals(planetNameChoices[input])) {
				jupiter();
			}
			else if ("Earth".equals(planetNameChoices[input])) {
				earth();
			}

			else if ("Mars".equals(planetNameChoices[input])) {
				mars();
			}

			else if ("Neptune".equals(planetNameChoices[input])) {
				mars();
			}

			coin -= 4;
		} else {
			System.out.println("You cannot afford this");
		}
	}

	public void jumboPlanetPack() {
		String[] planetName = {"Pluto", "Mercury", "Uranus", "Venus", "Saturn", "Jupiter","Earth","Mars", "Neptune"};
		String[] planetNameChoices = new String[5];
		if (coin >= 6) {
			for (int x = 0; x < planetNameChoices.length; x++) {
				int z = (int) (Math.random() * planetName.length);
				planetNameChoices[x] = planetName[z];
				System.out.print("| " + planetNameChoices[x] + " (" + x + ") |");
			}
			System.out.print(": ");
			int input = scanner.nextInt();
			if ("Pluto".equals(planetNameChoices[input])) {
				pluto();
			}
			else if ("Mercury".equals(planetNameChoices[input])) {
				mercury();
			}
			else if ("Uranus".equals(planetNameChoices[input])) {
				uranus();
			}
			else if ("Venus".equals(planetNameChoices[input])) {
				venus();
			}
			else if ("Saturn".equals(planetNameChoices[input])) {
				saturn();
			}
			else if ("Jupiter".equals(planetNameChoices[input])) {
				jupiter();
			}
			else if ("Earth".equals(planetNameChoices[input])) {
				earth();
			}

			else if ("Mars".equals(planetNameChoices[input])) {
				mars();
			}

			else if ("Neptune".equals(planetNameChoices[input])) {
				mars();
			}
			input = scanner.nextInt();
			if ("Pluto".equals(planetNameChoices[input])) {
				pluto();
			}
			else if ("Mercury".equals(planetNameChoices[input])) {
				mercury();
			}
			else if ("Uranus".equals(planetNameChoices[input])) {
				uranus();
			}
			else if ("Venus".equals(planetNameChoices[input])) {
				venus();
			}
			else if ("Saturn".equals(planetNameChoices[input])) {
				saturn();
			}
			else if ("Jupiter".equals(planetNameChoices[input])) {
				jupiter();
			}
			else if ("Earth".equals(planetNameChoices[input])) {
				earth();
			}

			else if ("Mars".equals(planetNameChoices[input])) {
				mars();
			}

			else if ("Neptune".equals(planetNameChoices[input])) {
				mars();
			}

			coin -= 6;
		} else {
			System.out.println("You cannot afford this");
		}
	}
	public void neptune() {
		score.neptune();
	}

	public void mars() {
		score.mars();
	}

	public void earth() {
		score.earth();
	}

	public void jupiter() {
		score.jupiter();
	}

	public void saturn() {
		score.saturn();
	}

	public void venus() {
		score.venus();
	}

	public void uranus() {
		score.uranus();
	}

	public void pluto() {
		score.pluto();
	}

	public void mercury() {
		score.mercury();
	}

	public void jumboCardPack(){
		if (coin >= 5) {
			Card[] choices = new Card[5];
			for (int x = 0; x < choices.length; x++) {
				choices[x] = new Card((int) (Math.random() * 4) + 1, (int) (Math.random() * 13) + 1);
				System.out.print("| " + choices[x].returnValue() + " (" + x + ") |");
			}
			System.out.print(": ");
			int input = scanner.nextInt();
			addCard(choices[input]);
			input = scanner.nextInt();
			addCard(choices[input]);
			System.out.println("-----------------------------------------------------------------");
			coin -= 4;
		} else {
			System.out.println("You cannot afford this");
		}
	}

	public void addCard(Card card) {
		selectedCard.add(card);
	}

	public ArrayList<Card> getBoughtCard() {
		return selectedCard;
	}

	public void reroll() {
		for (int x = 0; x < packs.length; x++) {
			packs[x] = (int) (Math.random() * packsName.length-1);
		}
		for (int x = 0; x < joker.length; x++) {
			joker[x] = (int) (Math.random() * jokerName.length-1);
		}
		coin --;
	}
}
