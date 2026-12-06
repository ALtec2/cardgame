import java.util.*;
public class Play{ 
	private Deck deck;
	private ArrayList<Card> playerHand = new ArrayList<>();
	private ArrayList<Card> selectedHand = new ArrayList<>();
	private Scanner scanner = new Scanner(System.in); 
	private Score scoreClass = new Score(); 
	private int amountOfPlay = 5; 
	private int amountOfDiscard = 3;
	private int quota = 999;
	private int score = 0;

	public Play(){
		deck = new Deck();
	}

	public void nextRound(){
		int inputInt;
		String inputString;
		while(score < quota && amountOfPlay != 0){
			drawToEight();
			printHand();
			System.out.println("Pick to Discard(0)("+ amountOfDiscard+" left) or Play(1)("+ amountOfPlay+ " left)" );
			System.out.println("Score: "+ score+" Quota: "+ quota);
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
			}
		}
	}

	public void drawToEight(){
		while(playerHand.size() <  8){
			 playerHand.add(deck.getDeck().remove(0));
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
