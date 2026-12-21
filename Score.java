import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class Score{
	private ArrayList<Card> selectedHand;
	private ArrayList<Card> scoredCard = new ArrayList<>();
	private ArrayList<Card> cardThisAnte = new ArrayList<>();

	public int clubDisable = 0;
	public int psychicDisable = 0;
	public int spadeDisable = 0;
	public int diamondDisable = 0;
	public int disablePastCard = 0;
	public int heartDisable = 0;
	public int mouthDisable = 0;
	public int eyeDisable = 0;
	public int plantDisable = 0;
	public int x = 0;
	public int[] x2 = new int[9];
	public int maxJokerCount = 5;
	private boolean fourFinger = false;
	private int count = 1;
	private int repeat = 0;

	public static ArrayList<String> jokerBench = new ArrayList<>();

	public static int highCardChip = 5;
	public static int highCardMult = 1;

	public static int pairCardChip = 10;
	public static int pairCardMult = 2;

	public static int doublePairChip = 20;
	public static int doublePairMult = 2;

	public static int threeOfAKindChip = 30;
	public static int threeOfAKindMult = 3; 

	public static int straightChip = 30;
	public static int straightMult = 4;

	public static int flushChip = 35;
	public static int flushMult = 4;

	public static int fullHouseChip = 40;
	public static int fullHouseMult = 4;

	public static int fourOfAKindChip = 60;
	public static int fourOfAKindMult = 7;

	public static int straightFlushChip = 100;
	public static int straightFlushMult = 8;

	private int mult = 0;
	private int chip = 0;

	private boolean pairThisRound = false;
	private boolean threeOfAKindThisRound = false;
	private boolean twoPairThisRound = false;
	private boolean straighThisRound = false;
	private boolean flushThisRound = false;

	public Score(){
		;
	}	

	public int caluclateScore(ArrayList<Card> selectedHand){
		pairThisRound = false;
		threeOfAKindThisRound = false;
		twoPairThisRound = false;
		straighThisRound = false;
		flushThisRound = false;
		int count = 0;
		this.selectedHand = selectedHand;
		this. mult = 0;
	 	this. chip = 0;
		scoredCard.clear();
		selectedHand.sort(Comparator.comparingInt(Card::getValue).reversed());
		if (clubDisable == 1) {
		    selectedHand.removeIf(c -> c.getSuit() == 2);
		}
		else if (psychicDisable == 1) {
		    if(selectedHand.size() != 5){
		    	System.out.println("Must put five cards");
		    	chip+= 0;
		    }
		}
		else if(spadeDisable ==1){
			 selectedHand.removeIf(c -> c.getSuit() == 1);
		}
		else if(diamondDisable ==1){
			//System.out.println(selectedHand.get(0).getSuit());
			 selectedHand.removeIf(c -> c.getSuit() == 0);
		}
		else if(disablePastCard == 1&& cardThisAnte != null){
			for(Card card : cardThisAnte){
				selectedHand.removeIf(c -> c.getSuit() == card.getSuit()&&c.getValue()==card.getValue());
			}
		}
		else if(heartDisable ==1){
			 selectedHand.removeIf(c -> c.getSuit() == 3);
		}
		else if(plantDisable ==1){
			 selectedHand.removeIf(c -> c.getValue() > 10);
		}

		if(eyeDisable == 1){
			if(checkIfFourOfAKind() && x2[0] == 0){
				x2[0] = 1;
				chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+fourOfAKindChip);
				mult += fourOfAKindMult;
			}
			else if(checkIfConsecutive()||(checkIfConsecutive2() && fourFinger)){
				if(((checkIfFlush2() &&fourFinger) ||checkIfFlush())&& x2[1] == 0){
					x2[1] = 1;
					System.out.println("Straight Flush");
					chip += (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightFlushChip);
					mult += straightFlushMult;
				}
				if(x2[2] == 0){
					x2[2] = 1;
					System.out.println("Straight");
					chip += (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightChip);
					mult += straightMult;
					straighThisRound = true;
				}
			}
			else if(((checkIfFlush2() &&fourFinger) ||checkIfFlush())&& x2[3] == 0){
					if(x2[3] == 0){
						x2[3] = 1;
						System.out.println("Flush");
						chip += (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+flushChip);
						mult += flushMult;
						flushThisRound = true;
					}
				}
			else if(checkIfThreeOfAKind()&& x2[4] == 0){
				if(checkIfPairs()&& x2[4] == 0){
					x2[4] = 1;
					System.out.println("Full House");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+fullHouseChip);
					mult += fullHouseMult;
				}
				if(x2[5] == 0){
					x2[5] = 1;
					System.out.println("Three of a kind");
					chip+=(scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+threeOfAKindChip);
					mult += threeOfAKindMult;
					threeOfAKindThisRound = true;
				}
			}
			else if(checkIfPairs()){
				if(checkIfPairs()&&x2[6] == 0){
					x2[6] = 1;
					System.out.println("Double Pair");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+doublePairChip);
					mult += doublePairMult;
					twoPairThisRound = true;
				}
				if (checkIfPairs() && x2[7] == 0) {
				    x2[7] = 1;
				    System.out.println("Pair");
				    chip+= (scoredCard.get(0).getValue() + scoredCard.get(1).getValue() + pairCardChip);
				    mult += pairCardMult;
				    pairThisRound = true;
				}
			}
			if (x2[8] == 0) {
			    x2[8] = 1;
			    System.out.println("High Card");
			    chip+= (selectedHand.get(0).getValue() + highCardChip);
			    mult += highCardMult;
			}

		}
		else if(mouthDisable == 0 || x == 0){
			if(selectedHand.isEmpty()){
				System.out.println("No Scoring Avalible");
				chip+= 0;
				mult += 0;
			}
			else if(checkIfFourOfAKind()){
				x = 1;
				chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+fourOfAKindChip);
				mult += fourOfAKindMult;
			}
			else if(checkIfConsecutive()||(checkIfConsecutive2() && fourFinger)){
				if(((checkIfFlush2() &&fourFinger) ||checkIfFlush())){
					x = 2;
					System.out.println("Straight Flush");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightFlushChip);
					mult += straightFlushMult;
				} 
				x =3;
				System.out.println("Straight");
				chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightChip);
				mult+= straightMult;
				straighThisRound = true;
			}
			else if(((checkIfFlush2() &&fourFinger) ||checkIfFlush())){
					x = 4;
					System.out.println("Flush");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+flushChip);
					mult+= flushMult;
					flushThisRound = true;
				}
			else if(checkIfThreeOfAKind()){
				if(checkIfPairs()){
					x = 5;
					System.out.println("Full House");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+fullHouseChip);
					mult += fullHouseMult;
				}
				x = 6;
				System.out.println("Three of a kind");
				chip+=(scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+threeOfAKindChip);
				mult += threeOfAKindMult;
				threeOfAKindThisRound = true;

			}
			else if(checkIfPairs()){
				if(checkIfPairs()){
					x = 7;
					System.out.println("Double Pair");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+doublePairChip);
					mult+= doublePairMult;
					twoPairThisRound = true;
				}
				x = 8;
				System.out.println("Pair");
				chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+pairCardChip);
				mult+= pairCardMult;
				pairThisRound = true;
			}
			x = 9;
			System.out.println("High Card");
			chip+= (selectedHand.get(0).getValue()+highCardChip);
			mult+= highCardMult;
		}

		else{
			if(checkIfFourOfAKind()){
				if(x==1){
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+fourOfAKindChip);
					mult+= fourOfAKindMult;
				}
			}
			else if(checkIfConsecutive()||(checkIfConsecutive2() && fourFinger)){
				if(((checkIfFlush2() &&fourFinger) ||checkIfFlush())){
					if(x==2){
						System.out.println("Straight Flush");
						chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightFlushChip);
						mult+= straightFlushMult;
					}
				} 
				if(x==3){
					System.out.println("Straight");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightChip);
					mult+= straightMult;
					straighThisRound = true;
				}
			}
			else if(((checkIfFlush2() &&fourFinger) ||checkIfFlush())){
					if(x == 4){
						System.out.println("Flush");
						chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+flushChip);
						mult += flushMult;
						flushThisRound = true;
					}
				}
			else if(checkIfThreeOfAKind()){
				if(checkIfPairs()){
					if(x == 5){
						System.out.println("Full House");
						chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+fullHouseChip);
						mult += fullHouseMult;
					}
				}
				if(x == 6){
					System.out.println("Three of a kind");
					chip+=(scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+threeOfAKindChip);
					mult+=threeOfAKindMult;
					threeOfAKindThisRound = true;
				}
			}
			else if(checkIfPairs()){ 
				if(checkIfPairs()){
					if(x == 7){
						System.out.println("Double Pair");
						chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+doublePairChip);
						mult += doublePairMult;
						twoPairThisRound = true;
					}
				}
				if(x == 8){
					System.out.println("Pair");
					chip+= (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+pairCardChip);
					mult += pairCardMult;
					pairThisRound = true;
				}
			}
			else if(x == 9){
				System.out.println("High Card");
				chip+= (selectedHand.get(0).getValue()+highCardChip); 
				mult += highCardMult;
			}
		}

		return calcScore();
	}

	public int calcScore(){
		calcJoker();
		return chip*mult;
	}

	public void calcJoker(){
		for(String s : jokerBench){
			if(s.equals("Joker")){
				mult += 4;
			}
			if(s .equals("Greedy Joker")){
				for(Card card : selectedHand){
					if(card.getSuit() == 0){
						mult += 3;
						break;
					}
				}
			}
			if(s .equals("Lusty Joker")){
				for(Card card : selectedHand){
					if(card.getSuit() == 3){
						mult += 3;
						break;
					}
				}
			}
			if(s .equals("Wrathful Joker")){
				for(Card card : selectedHand){
					if(card.getSuit() == 1){
						mult += 3;
						break;
					}
				}
			}
			if(s .equals("Gluttonous Joker")){
				for(Card card : selectedHand){
					if(card.getSuit() == 2){
						mult += 3;
						break;
					}
				} 
			}
			if(s .equals("Jolly Joker")){
				if(pairThisRound){
					mult += 8;
				}
			}
			if(s .equals("Zany Joker")){
				if(threeOfAKindThisRound){
					mult += 12;
				}
			}
			if(s .equals("Mad Joker")){
				if(twoPairThisRound){
					mult += 10;
				}
			}
			if(s .equals("Crazy Joker")){
				if(straighThisRound){
					mult += 12;
				}
			}
			if(s .equals("Droll Joker")){
				if(flushThisRound){
					mult += 10;
				}
			}
			if(s .equals("Sly Joker")){
				if(pairThisRound){
					chip += 50;
				}
			}
			if(s .equals("Wily Joker")){
				if(threeOfAKindThisRound){
					chip += 100;
				}
			}
			if(s .equals("Clever Joker")){
				if(twoPairThisRound){
					chip += 80;
				}
			}
			if(s .equals("Devious Joker")){
				if(straighThisRound){
					chip += 100;
				}
			}
			if(s .equals("Crafty Joker")){
				if(flushThisRound){
					chip += 80;
				}
			}
			if(s .equals("Half Joker")){
				if(selectedHand.size()<3){
					mult += 20;
				}
			}
			if(s .equals("Joker Stencil")){
				mult*=maxJokerCount - jokerBench.size();
			}
			if(s .equals("Four Finger")){
				fourFinger = true;
			}
			if(s .equals("Banner")){
				chip += (30*Play.amountOfDiscard);
			}
			if(s .equals("Mystic Summit")){
				if(Play.amountOfDiscard == 0){
					mult += 15;
				}
			}
			if(s .equals("Loyalty Card")){
				if(count == 6){
					mult*=4;
					count = 0;
				}
				else{
					count++;
				}
			}
			if(s .equals("Misprint")){
				mult +=(int) (Math.random()*23);
			}
			if(s .equals("Dusk")){
				if(Play.amountOfPlay == 1){
					repeat ++;
					for(Card card : scoredCard){
						chip+=card.getValue();
					}
				}
			}
			if(s .equals("Raised Fist")){
				mult += scoredCard.get(0).getValue();
			}
			if(s .equals("Fibonacci")){
				for(Card card : selectedHand){
					if(card.getValue() == 1&&card.getValue() == 2&&card.getValue() == 3&&card.getValue() == 5&&card.getValue() == 8){
						mult+= 9;
					}
				}
			}

		}
	}

	public void neptune(){
		straightFlushChip+=40;
		straightFlushMult+=4;
		System.out.println("Straight Card Chips: " + straightChip + " | Straight Card Mult: "+ straightMult);
	}

	public void mars(){
		fourOfAKindChip+=30;
		fourOfAKindMult+=3;
		System.out.println("Four of a Kind Card Chips: " + fourOfAKindChip + " | Four of a Kind Card Mult: "+ fourOfAKindMult);
	}

	public void earth(){
		fullHouseChip+=25;
		fullHouseMult+=2;
		System.out.println("Flush Card Chips: " + fullHouseChip + " | Flush Card Mult: "+ fullHouseMult);
	}

	public void jupiter(){
		flushChip+=15;
		flushMult+=2;
		System.out.println("Flush Card Chips: " + flushChip + " | Flush Card Mult: "+ flushMult);
	}

	public void saturn(){
		straightChip+=30;
		straightMult+=4;
		System.out.println("Straight Card Chips: " + straightChip + " | Straight Card Mult: "+ straightMult);
	}

	public void venus(){
		threeOfAKindChip+=20;
		threeOfAKindMult+=2;
		System.out.println("Three of a Kind Card Chips: " + threeOfAKindChip + " | Three of a Kind Card Mult: "+ threeOfAKindMult);
	}

	public void uranus(){
		doublePairChip+=20;
		doublePairMult+=1;
		System.out.println("Double Pair Card Chips: " + doublePairChip + " | Double Pair Card Mult: "+ doublePairMult);
	}

	public void pluto(){
		highCardChip+=10;
		highCardMult+=1;
		System.out.println("High Card Chips: " + highCardChip + " | High Card Mult: "+ highCardMult);
	}

	public void mercury(){
		pairCardChip+=15;
		pairCardMult+=1;
		System.out.println("Pair Card Chips: " + pairCardChip + " | Pair Card Mult: "+ pairCardMult);
	}

	public Boolean checkIfPairs(){
		if (selectedHand.size() < 2) {
			return false;
		}
		for(int x = 0; x < selectedHand.size() - 1; x++ ){
			if(selectedHand.get(x).getValue() == selectedHand.get(x+1).getValue()){
				scoredCard.add(selectedHand.remove(x+1));
				scoredCard.add(selectedHand.remove(x));
				return true;
			}
		}
		return false;
	} 

	public Boolean checkIfThreeOfAKind(){
		if (selectedHand.size() < 3) {
			return false;
		}
		for(int x = 0; x < selectedHand.size() - 2; x++ ){
			if(selectedHand.get(x).getValue() == selectedHand.get(x+1).getValue()&&selectedHand.get(x+2).getValue()==selectedHand.get(x+1).getValue()){
				scoredCard.add(selectedHand.remove(x+2));
				scoredCard.add(selectedHand.remove(x+1));
				scoredCard.add(selectedHand.remove(x));
				return true;
			}
		}
		return false;
	}

	public Boolean checkIfFourOfAKind(){
		if (selectedHand.size() < 4) {
			return false;
		}
		for(int x = 0; x < selectedHand.size() - 1; x++ ){
			if(selectedHand.get(x).getValue() != selectedHand.get(x+1).getValue()){
				return false;
			}
		}
		if(selectedHand.get(0).getValue() == selectedHand.get(1).getValue()){
			scoredCard.add(selectedHand.remove(3));
			scoredCard.add(selectedHand.remove(2));
			scoredCard.add(selectedHand.remove(1));
			scoredCard.add(selectedHand.remove(0));
		}
		return true;
	}

	public Boolean checkIfConsecutive(){
		if (selectedHand.size() < 5) {
			return false;
		}
		for(int x = 0; x < selectedHand.size() - 1; x++ ){
			if(selectedHand.get(x).getValue() != selectedHand.get(x+1).getValue()+ 1){
				return false;
			}
		}
		scoredCard.add(selectedHand.remove(4));
		scoredCard.add(selectedHand.remove(3));
		scoredCard.add(selectedHand.remove(2));
		scoredCard.add(selectedHand.remove(1));
		scoredCard.add(selectedHand.remove(0));
		return true; 
	}

	public Boolean checkIfConsecutive2(){
		int fail = 0;
		ArrayList<Card> hand = new ArrayList<>(selectedHand);
		if (selectedHand.size() < 4 ){
			return false;
		}
		for(int x = 0; x < hand.size() - 1; x++ ){
			if(hand.get(x).getValue() != hand.get(x+1).getValue()+ 1){
				hand.remove(x);
				fail++;
			}
		}
		if(fail < 2){
			return false;
		}
		scoredCard.add(new Card(0,0));
		scoredCard.add(hand.remove(3));
		scoredCard.add(hand.remove(2));
		scoredCard.add(hand.remove(1));
		scoredCard.add(hand.remove(0));
		return true; 
	}

	public Boolean checkIfFlush(){
		if (selectedHand.size() < 5) {
			return false;
		}
		for(int x = 0; x < selectedHand.size() - 1; x++ ){
			if(selectedHand.get(x).getSuit() != selectedHand.get(x+1).getSuit() ){
				return false;
			}
		}
		scoredCard.add(selectedHand.remove(4));
		scoredCard.add(selectedHand.remove(3));
		scoredCard.add(selectedHand.remove(2));
		scoredCard.add(selectedHand.remove(1));
		scoredCard.add(selectedHand.remove(0));
		return true;
	}

	public Boolean checkIfFlush2(){
		int fail = 0;
		ArrayList<Card> hand = new ArrayList<>(selectedHand);
		if (hand.size() < 4) {
			return false;
		}
		for(int x = 0; x < hand.size() - 1; x++ ){
			if(hand.get(x).getSuit() != hand.get(x+1).getSuit() ){
				hand.remove(x);
				fail++;
			}
		}
		if(fail < 2){
			return false;
		}
		scoredCard.add(new Card(0,0));
		scoredCard.add(hand.remove(3));
		scoredCard.add(hand.remove(2));
		scoredCard.add(hand.remove(1));
		scoredCard.add(hand.remove(0));
		return true;
	}

	public void setCardThisAnte(ArrayList<Card> cardThisAnte) {
    	this.cardThisAnte = cardThisAnte;
	}

}
