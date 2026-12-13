import java.util.*;

public class Store {
	private Scanner scanner = new Scanner(System.in);
	private String[] itemName = {"Card Pack(3)", "Jumbo Card Pack(4)", "Planet Pack", "Empty"};
	private int[] item = new int[5];
	private ArrayList<Card> selectedCard = new ArrayList<>();
	private int coin = 0;
	private Score score = new Score();

	public Store() {
	}

	public void openStore(int coin) { 
		this.coin = coin;
		selectedCard.clear();
		System.out.println("Card Shop");
		System.out.println("| Reroll: 6 | Leave Shop: 0 | Coin: " + this.coin+ " |");
		int input = 1;
		reroll();
		while (input != 0) {
			System.out.print("| " + itemName[item[0]] + " (1) | " + itemName[item[1]] + " (2) | " + itemName[item[2]] + " (3) | " + itemName[item[3]] + " (4) | " + itemName[item[4]] + " (5) |: ");
			input = scanner.nextInt();
			if (input == 6) {
				reroll();
			} else if (input >= 1 && input <= 5) {
				if ("Card Pack(3)".equals(itemName[item[input - 1]])) {
					cardPack();
					item[input - 1] = 3;
				} else if ("Jumbo Card Pack(4)".equals(itemName[item[input - 1]])) {
					jumboCardPack();
					item[input - 1] = 3;
				} else if ("Planet Pack".equals(itemName[item[input - 1]])) {
					planetPack();
					item[input - 1] = 3;
				}
			}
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
		} else {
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
		for (int x = 0; x < item.length; x++) {
			item[x] = (int) (Math.random() * 3);
		}
	}
}
