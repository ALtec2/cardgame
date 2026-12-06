import java.util.Scanner;
import java.util.ArrayList;

public class Score{
	private ArrayList<Card> cardEffected = new ArrayList<>();
	private ArrayList<Card> selectedHand;
	private int[] cardValues;
	private ArrayList<Card> pickedCard = new ArrayList<>();
	public Score(){
		;
	}
	public int caluclateScore(ArrayList<Card> selectedHand){
		this.selectedHand = selectedHand;
		if(checkIfPairs()){
			if(checkIfPairs()){
				return (pickedCard.get(0).getValue()+pickedCard.get(1).getValue()+pickedCard.get(2).getValue()+pickedCard.get(3).getValue()+20)*2;
			}
			return (pickedCard.get(0).getValue()+pickedCard.get(1).getValue()+10)*2;
		}
		return selectedHand.get(0).getValue()+5; 
	}

	public Boolean checkIfPairs(){
		cardValues = new int[selectedHand.size()];
		int count = 0;
		for(Card card : selectedHand){
			cardValues[count] = card.getValue();
			count++;
		} 
		for(int x = 0; x < cardValues.length-1; x++){
			if(cardValues[x]== cardValues[x+1]){
				pickedCard.add( selectedHand.get(x)); 
				cardValues[x] = -1;
				pickedCard.add( selectedHand.get(x+1));
				cardValues[x+1] = -2;
				return true;
			}
		}
		return false;

	}

}
