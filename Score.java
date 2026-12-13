import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class Score{
	private ArrayList<Card> selectedHand;
	private ArrayList<Card> scoredCard = new ArrayList<>();


	public Score(){
		;
	}
	public int caluclateScore(ArrayList<Card> selectedHand){
		this.selectedHand = selectedHand;
		scoredCard.clear();
		selectedHand.sort(Comparator.comparingInt(Card::getValue).reversed());
		if(checkIfConsecutive()){
			if(checkIfFlush()){
				System.out.println("Straight Flush");
				return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+100)*8;
			}
			System.out.println("Straight");
			return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+scoredCard.get(4).getValue()+30)*4;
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
			return(scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+30)*3;

		}
		else if(checkIfPairs()){
			if(checkIfPairs()){
				System.out.println("Double Pair");
				return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+scoredCard.get(2).getValue()+scoredCard.get(3).getValue()+20)*2;
			}
			System.out.println("Pair");
			return (scoredCard.get(0).getValue()+scoredCard.get(1).getValue()+10)*2;
		}
		System.out.println("High Card");
		return selectedHand.get(0).getValue()+5; 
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
		else{
			scoredCard.add(selectedHand.remove(4));
			scoredCard.add(selectedHand.remove(3));
			scoredCard.add(selectedHand.remove(2));
			scoredCard.add(selectedHand.remove(1));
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

}
