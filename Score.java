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

	public int highCardChip = 5;
	public int highCardMult = 1;

	public int pairCardChip = 10;
	public int pairCardMult = 2;

	public int doublePairChip = 20;
	public int doublePairMult = 2; 

	public int threeOfAKindChip = 30;
	public int threeOfAKindMult = 3; 

	public int straightChip = 30;
	public int straightMult = 4;

	public int flushChip = 35;
	public int flushMult = 4;

	public int fullHouseChip = 40;
	public int fullHouseMult = 4;

	public int fourOfAKindChip = 60;
	public int fourOfAKindMult = 7;

	public int straightFlushChip = 100;
	public int straightFlushMult = 8;



	public Score(){ 
		;
	}

	

	public int caluclateScore(ArrayList<Card> selectedHand){
		int count = 0;
		this.selectedHand = selectedHand;
		scoredCard.clear(); 
		selectedHand.sort(Comparator.comparingInt(Card::getValue).reversed());
		if (clubDisable == 1) {
		    selectedHand.removeIf(c -> c.getSuit() == 2);
		}
		else if (psychicDisable == 1) {
		    if(selectedHand.size() != 5){
		    	System.out.println("Must put five cards");
		    	return  0;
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


		
		if(selectedHand.isEmpty()){
			System.out.println("No Scoring Avalible");
			return 0;
		}
		else if(checkIfFourOfAKind()){
			return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+fourOfAKindChip)*fourOfAKindMult;
		}
		else if(checkIfConsecutive()){
			if(checkIfFlush()){
				System.out.println("Straight Flush");
				return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightFlushChip)*straightFlushMult;
			}
			System.out.println("Straight");
			return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+straightChip)*straightMult;
		}
		else if(checkIfFlush()){
				System.out.println("Flush");
				return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+35)*4;
			}
		else if(checkIfThreeOfAKind()){
			if(checkIfPairs()){
				System.out.println("Full House");
				return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+40)*4;

			}
			System.out.println("Three of a kind");
			return(scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+threeOfAKindChip)*threeOfAKindMult;

		}
		else if(checkIfPairs()){
			if(checkIfPairs()){
				System.out.println("Double Pair");
				return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+doublePairChip)*doublePairMult;
			}
			System.out.println("Pair");
			return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+pairCardChip)*pairCardMult;
		}
		System.out.println("High Card");
		return (selectedHand.get(0).getValue()+highCardChip)*highCardMult; 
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
		/*else{
			scoredCard.add(selectedHand.remove(4));
			scoredCard.add(selectedHand.remove(3));
			scoredCard.add(selectedHand.remove(2));
			scoredCard.add(selectedHand.remove(1));
		}*/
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

	public void setCardThisAnte(ArrayList<Card> cardThisAnte) {
    	this.cardThisAnte = cardThisAnte;
	}

}
