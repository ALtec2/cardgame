import java.util.ArrayList;
import java.util.Scanner;

public class Play{ 
	private Deck deck;
	private ArrayList<Card> playerHand = new ArrayList<>();
	private ArrayList<Card> selectedHand = new ArrayList<>();
	private Scanner scanner = new Scanner(System.in); 
	private int amountOfPlay = 5; 
	private int amountOfDiscard = 3;
	private int quota = 1;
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
			System.out.println("Pick to Discard(0)("+ amountOfDiscard+" left) or Play(0)("+ amountOfPlay+ " left)" );
			inputInt = scanner.nextInt();
			if(inputInt == 0 && amountOfDiscard != 0){
				System.out.println("Pick cards to Discard");
				scanner.nextLine();
				pickedHand(scanner.nextLine());
				amountOfDiscard--;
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
		int n;
		while(input.indexOf(" ") != -1){
			
			number = input.substring(0, input.indexOf(" "));
			selectedHand.add(playerHand.remove(Integer.parseInt(number)));
			input=input.substring(input.indexOf(" ")+1);
			
		}
		if(input.indexOf(" ") == -1){
			selectedHand.add(playerHand.remove(Integer.parseInt(input)));
		}
	}

	public void discard(){
		selectedHand.clear();
	} 




} 
