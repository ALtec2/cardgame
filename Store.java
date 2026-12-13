import java.util.*;
public class Store{
	private Scanner scanner = new Scanner(System.in);
	private String[] itemName = {"Card Pack", "Jumbo Card Pack", "Empty"};
	private int[] item = new int[5];
	private ArrayList<Card> selectedCard= new ArrayList<>();


	public Store(){
		;
	}

	public void openStore(){
		selectedCard.clear();
		System.out.println("Card Shop");
		System.out.println("| Reroll: 6 | Leave Shop: 0 |");
		int input = 1;
		reroll();
		while(input != 0){
			System.out.print("| "+itemName[item[0]] + " (1) | "+itemName[item[1]] + " (2) | "+itemName[item[2]] + " (3) | "+itemName[item[3]] + " (4) | "+itemName[item[4]] + " (5) |: ");
			input = scanner.nextInt();
			if(input == 6){
				reroll();
			}
			else if("Card Pack".equals(itemName[item[input-1]])){
			  	cardPack();
			  	item[input-1] = 1;
			}
		}
	}

	public void cardPack(){
		Card[] choices = new Card[3];
		for(int x = 0; x<choices.length;x++){
			choices[x] = new Card((int)(Math.random()*4)+1, (int)(Math.random()*13)+1);
			System.out.print("| " + choices[x].returnValue() + " (" + x + ") |");
		}
		System.out.print(": ");
		int input = scanner.nextInt();
		addCard(choices[input]);	
		System.out.println("-----------------------------------------------------------------");
	}

	public void jumboCardPack(){
		Card[] choices = new Card[5];
		for(int x = 0; x<choices.length;x++){
			choices[x] = new Card((int)(Math.random()*4)+1, (int)(Math.random()*13)+1);
			System.out.print("| " + choices[x].returnValue() + " (" + x + ") |");
		}
		System.out.print(": ");
		int input = scanner.nextInt();
		addCard(choices[input]);	
		System.out.println("-----------------------------------------------------------------");
	}

	public void addCard(Card card){
		selectedCard.add(card);
	}
 
	public ArrayList<Card> getBoughtCard(){
		return selectedCard;
	}

	public void reroll(){
		int test = 0;
		for(int x = 0; x<item.length; x++){
			item[x] = (int)(Math.random()*2);

		}
	}


}
  