import java.util.ArrayList;

public class Deck {
    private ArrayList<Card> deck = new ArrayList<>();

    public Deck() {
        for (int s = 0; s < 4; s++) {
            for (int v = 1; v <= 13; v++) {
                deck.add(new Card(s, v));
            }
        }
        shuffle();
    }

    public void shuffle(){
    	int randomPick = 0;
    	Card tempCard;
    	for(int x = deck.size()-1; x > 0; x--){
    		randomPick = (int)(Math.random()*deck.size()-1);
    		tempCard = deck.remove(randomPick);
    		deck.add(randomPick,deck.get(x-1));
    		deck.add(x,tempCard); 
    	}
    }

    public ArrayList<Card> getDeck(){
    	return deck;
    }

    public void add(Card card){
        deck.add(card);
    }
} 
