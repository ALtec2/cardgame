public class Card{
	private int suit = 0;
	private int value = 0;
	private String suitName;
	private String valueName;

	public Card(int suit, int value){
		this.value = value;
		this.suit = suit;
		suitFormat();
		valueFormat();
	}

	public void suitFormat(){
		if(suit == 1){
			suitName = "Spades";
		}
		else if(suit == 2){
			suitName = "Clubs";
		}
		else if(suit == 3){
			suitName = "Heart";
		}
		else{
			suitName = "Diamond";
		}
	}
	public void valueFormat(){
		if(value == 1){
			valueName = "Ace";
		}
		else if(value == 11){
			valueName = "Jack";
		}
		else if(value == 12){
			valueName = "Queen";
		}
		else if(value == 13){
			valueName = "King";
		}
		else{
			valueName = "" + value ;
		}
	}

	public String returnValue(){
		return valueName + " of " + suitName;
	}

	public int getValue(){
		return value;
	}

	public int getSuit(){
		return suit;
	}
	public Boolean equals(Card card){
		return value == card.getValue()&&suit == card.getSuit();
	}
}
