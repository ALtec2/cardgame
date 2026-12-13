import java.util.*;
public class Play{ 
	private Deck deck;
	private Deck drawDeck;
	private ArrayList<Card> playerHand = new ArrayList<>();
	private ArrayList<Card> selectedHand = new ArrayList<>();
	private Scanner scanner = new Scanner(System.in); 
	private Score scoreClass = new Score(); 
	private int amountOfPlay = 5; 
	private int amountOfDiscard = 3;
	private int quota = 100;
	private int score = 0;
	private int round = 1;
	private int discard = 0;
	private int gold = 0;
	private Store store = new Store();

	public Play(){
		deck = new Deck();
	}

	public void nextRound(){
		int inputInt;
		String inputString;
		while(true){
			drawDeck = deck;
			while(score < quota && amountOfPlay != 0){
				
				drawToEight();
				printHand();
				System.out.println("Pick to Discard(0)("+ amountOfDiscard+" left) or Play(1)("+ amountOfPlay+ " left)");
				System.out.println("Score: "+ score+" Quota: "+ quota+ " Gold: "+ gold);
				inputInt = scanner.nextInt();
				if(inputInt == 0 && amountOfDiscard != 0){
					System.out.println("Pick cards to Discard");
					scanner.nextLine();
					pickedHand(scanner.nextLine());
					amountOfDiscard--;
					discard();
				}
				else if(inputInt == 1 && amountOfPlay != 0){
					System.out.println("Pick cards to Play");
					scanner.nextLine();
					pickedHand(scanner.nextLine());
					amountOfPlay--;
					score += scoreClass.caluclateScore(selectedHand);
					selectedHand.clear();
				}
			}
			if(score < quota){
				System.out.println("Lose, Round Reach: " + round);
				break;
			}
			else{
				System.out.println("Round Complete");
				quota *= 1.5;
				round ++;
				score = 0;
				gold *= 1.05;
				gold += amountOfPlay*5;
				gold += amountOfDiscard*3;
				amountOfPlay = 5;
				amountOfDiscard = 3;
				drawDeck = deck;
				playerHand.clear();
				System.out.println("Store");
				store.openStore();
				for(Card card : store.getBoughtCard()){
					deck.add(card);
				}

			}
		}
	}

	public void drawToEight(){
		while(playerHand.size() <  8){
			 playerHand.add(drawDeck.getDeck().remove(0));
		}
	}
 
	public void printHand(){
		int count = 0;
		for(Card card: playerHand){
			System.out.print("| "+ card.returnValue() + " (" + count+ ") |");
			count++;
		}
		System.out.println("");
	}

	public void pickedHand(String input){
		String number; 
		ArrayList<Integer> n = new ArrayList<>();
		while(input.indexOf(" ") != -1){ 
			number = input.substring(0, input.indexOf(" "));
			selectedHand.add(playerHand.get(Integer.parseInt(number)));
			n.add(Integer.parseInt(number)) ;
			input=input.substring(input.indexOf(" ")+1);
		}
		if(input.indexOf(" ") == -1){
			selectedHand.add(playerHand.get(Integer.parseInt(input)));
			n.add(Integer.parseInt(input));
		}
		Collections.sort(n, Collections.reverseOrder());
		for(int i: n){
			playerHand.remove(i);
		}
	}

	public void discard(){
		selectedHand.clear();
	}

	






} 
