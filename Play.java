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
	private int coin = 0;
	private int anteCount = 0;
	private Store store = new Store();
	private ArrayList<String>  bossName = new ArrayList<>();//List.of("The Hook", "The Club" ,"The Psychic","The Goad", "The Window", "The Manacle", "The Pillar", "The Head"));
	private int play = 0;
	private int lost = 0; 
	private int psychicDisable = 0;
	private int handSize = 8;
	public ArrayList<Card> cardThisAnte = new ArrayList<>();
	private ArrayList<Card> hiddenCard = new ArrayList<>();
	private int houseDisable = 0;
	private int wheelDisable = 0;
	

	public Play(){
		deck = new Deck();
	}

	public void nextRound(){
		int inputInt;
		String inputString;
		while(true){
			drawDeck = deck;
			while((score < quota && amountOfPlay != 0)&&lost == 0){
				gameStuff();
			}
			endOfRound();
		}
	}

	public void drawToEight(){
		while(playerHand.size() <  handSize){
			 playerHand.add(drawDeck.getDeck().remove(0));
			 if(wheelDisable == 1){
			 	if(Math.random() > 6.0/7.0){
			 		hiddenCard.add(playerHand.get(playerHand.size()-1));
			 	}
			 }
		}
	}
 
	public void printHand() {
	    int count = 0;
	    for (Card card : playerHand) {
	        int hidden = 0;
	        if (houseDisable == 1) {
	            for (Card cardHidden : hiddenCard) {
	                if (card.equals(cardHidden)) {
	                    hidden = 1;
	                    break;
	                }
	            }
	        }
	        if (hidden == 1) {
	            System.out.print("| Hidden (" + count + ") |");
	        } else {
	            System.out.print("| " + card.returnValue() + " (" + count + ") |");
	        }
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
			cardThisAnte.add(playerHand.get(Integer.parseInt(input)));
			n.add(Integer.parseInt(input));
		}
		Collections.sort(n, Collections.reverseOrder());
		if(psychicDisable == 1){
			if(selectedHand.size()==5){
				for(int i: n){
					playerHand.remove(i);
				}
			}
			else{
				amountOfPlay++;
			}
		}
		else{
			for(int i: n){
				playerHand.remove(i);
			}
		}
		
	}

	public void discard(){
		selectedHand.clear();
	}

	public void bossRound(){
		bossName.add("The Arm");
		int random = 0;
		int randomBoss = (int)((Math.random()*bossName.size()));
		drawDeck = deck;

		if(bossName.get(randomBoss).equals("The Hook")){
			System.out.println("The Hook");
			quota*=2;
			play = 0;
			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
				if(play == 1){
					random = (int)(Math.random()*playerHand.size());
					selectedHand.add(playerHand.get(random));
					playerHand.remove(random);
					random = (int)(Math.random()*playerHand.size());
					selectedHand.add(playerHand.get(random));
					playerHand.remove(random);
					discard();
					play = 0;
				}
			}
			quota/=2;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Club")){
			scoreClass.clubDisable =1;
			System.out.println("The Club");
			quota*=2;
			play = 0;

			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
				
			}
			quota/=2;
			scoreClass.clubDisable = 0;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Psychic")){
			scoreClass.psychicDisable =1;
			psychicDisable = 1;
			System.out.println("The Psychic");
			quota*=2;
			play = 0;

			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
			}
			quota/=2;
			scoreClass.psychicDisable = 0;
			psychicDisable = 0;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Goad")){
			scoreClass.spadeDisable =1;
			System.out.println("The Goad");
			quota*=2;
			play = 0;

			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
				
			}
			quota/=2;
			scoreClass.spadeDisable = 0;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Window")){
			scoreClass.diamondDisable =1;
			System.out.println("The Window");
			quota*=2;
			play = 0;

			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
				
			}
			quota/=2;
			scoreClass.diamondDisable = 0;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Manacle")){
			handSize --;
			System.out.println("The Manacle");
			quota*=2;
			play = 0;
			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
				
			}
			quota/=2;
			handSize ++;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Pillar")){
			scoreClass.disablePastCard = 1;
			System.out.println("The Pillar");
			scoreClass.setCardThisAnte(cardThisAnte);
			quota*=2;
			play = 0;
			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
			}
			quota/=2;
			scoreClass.disablePastCard = 0;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Head")){
			scoreClass.clubDisable =1;
			System.out.println("The Head");
			quota*=2;
			play = 0;

			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
				
			}
			quota/=2;
			scoreClass.clubDisable = 0;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The House")){
			houseDisable =1;
			hiddenCard.clear();
			System.out.println("The House");
			quota*=2;
			play = 0;
			while((score < quota && amountOfPlay != 0) && lost == 0){
				houseGameStuff();
			}
			quota/=2;
			houseDisable = 0;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Wall")){
			System.out.println("The Wall");
			quota*=4;
			play = 0;
			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
			}
			quota/=4;
			endOfRound();
		}
		else if(bossName.get(randomBoss).equals("The Wheel")){
			houseDisable =1;
			wheelDisable = 1;
			hiddenCard.clear();
			System.out.println("The Wheel");
			quota*=2;
			play = 0;
			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
			}
			quota/=2;
			endOfRound();
			houseDisable =0;
			wheelDisable = 0;
		}
		/*else if(bossName.get(randomBoss).equals("The Arm")){
			System.out.println("The Arm");
			quota*=2;
			play = 0;
			while((score < quota && amountOfPlay != 0) && lost == 0){
				gameStuff();
			}
			quota/=2;
			endOfRound();
		}*/

		//"The Arm", "The Fish", "The Mouth", "The Needle", "The Flint"

	}

	public void houseGameStuff(){
		int inputInt;
		String inputString;
		
		drawToEight();
		hiddenCard.addAll(playerHand);
		printHand();
		
		System.out.println("Pick to Discard(0)("+ amountOfDiscard+" left) or Play(1)("+ amountOfPlay+ " left)");
		System.out.println("Score: "+ score+" Quota: "+ quota+ " Coin: "+ coin);
		inputInt = scanner.nextInt();
		if(inputInt == 0 && amountOfDiscard != 0){
			System.out.println("Pick cards to Discard");
			scanner.nextLine();
			pickedHand(scanner.nextLine());
			amountOfDiscard--;
			discard();
			play = 0;
		}
		else if(inputInt == 1 && amountOfPlay != 0){
			System.out.println("Pick cards to Play");
			scanner.nextLine();
			pickedHand(scanner.nextLine());
			amountOfPlay--;
			score += scoreClass.caluclateScore(selectedHand);
			selectedHand.clear();
			play = 1;
		}
	}

	public void gameStuff(){
		int inputInt;
		String inputString;
		
		drawToEight();
		printHand();
		System.out.println("Pick to Discard(0)("+ amountOfDiscard+" left) or Play(1)("+ amountOfPlay+ " left)");
		System.out.println("Score: "+ score+" Quota: "+ quota+ " Coin: "+ coin);
		inputInt = scanner.nextInt();
		if(inputInt == 0 && amountOfDiscard != 0){
			System.out.println("Pick cards to Discard");
			scanner.nextLine();
			pickedHand(scanner.nextLine());
			amountOfDiscard--;
			discard();
			play = 0;
		}
		else if(inputInt == 1 && amountOfPlay != 0){
			System.out.println("Pick cards to Play");
			scanner.nextLine();
			pickedHand(scanner.nextLine());
			amountOfPlay--;
			score += scoreClass.caluclateScore(selectedHand);
			selectedHand.clear();
			play = 1;
		}
	}

	public void endOfRound(){ 
		if(score < quota){
				System.out.println("Lose, Round Reach: " + round);
				lost = 1;
			}
			else{
				System.out.println("Round Complete");
				quota *= 2;
				round ++;
				score = 0;
				coin *= 1.05;
				coin += amountOfPlay*2;
				coin += amountOfDiscard*1;
				amountOfPlay = 5;
				amountOfDiscard = 3;
				drawDeck = deck;
				playerHand.clear();
				System.out.println("Store");
				store.openStore(coin);
				for(Card card : store.getBoughtCard()){
					deck.add(card);
				}
				if(anteCount == 2){
					bossName.addAll(List.of("The House", "The Wall" ,"The Wheel","The Arm", "The Fish", "The Mouth", "The Needle", "The Flint"));
				}
				if(round%3 == 0 && round != 0){
					bossRound();
					anteCount++;
					cardThisAnte.clear();
				}
			}
	}
} 
