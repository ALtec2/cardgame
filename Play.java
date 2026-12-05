import java.util.ArrayList;
import java.util.Scanner;

public class Play{ 
	private ArrayList<Card> playerHand = new ArrayList<>();
	private ArrayList<Card> remainingDeck = new ArrayList<>();
	private Scanner scanner = new Scanner(System.in);
	private int input = 0;

	public Play(ArrayList<Card> deck){
		remainingDeck = deck;
		drawToEight();
	}

	public void drawToEight(){
		while(playerHand.size() <= 8 && !(remainingDeck.isEmpty())){
			playerHand.add(remainingDeck.remove(0));
		}
	}

	public void printplayerHand(){
		int count = 0;
		for(Card card: playerHand){
			System.out.print("| "+card + " ("+ count+ ") |");
			count ++;
		}
	}

	public void getremainingDeck(){
		System.out.print(remainingDeck);
	}

	public void playRound(){
		printplayerHand();
		System.out.print("Discard(0) or Play(1): ");
		input = scanner.nextInt();


	}

} 