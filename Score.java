import java.util.Scanner;
import java.util.ArrayList;

public class Score{
	public Score(){
		;
	}

	private ArrayList<Card> selectedHand;
	public int caluclateScore(ArrayList<Card> selectedHand){
		this.selectedHand = selectedHand;
		return selectedHand.get(0).getValue()+5; 
	}

	
}
