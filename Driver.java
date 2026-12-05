public class Driver{ 
	public static void main(String[] args) {
    	Deck deck = new Deck();
    	Play play = new Play(deck.getDeck());

    	play.playRound();
    }
}